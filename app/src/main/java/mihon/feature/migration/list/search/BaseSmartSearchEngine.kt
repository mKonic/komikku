package mihon.feature.migration.list.search

import com.aallam.similarity.NormalizedLevenshtein
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import tachiyomi.core.common.util.QuerySanitizer.sanitize
import java.util.Locale
import kotlin.math.pow

typealias SearchAction<T> = suspend (String) -> List<T>

abstract class BaseSmartSearchEngine<T>(
    private val extraSearchParams: String? = null,
    private val eligibleThreshold: Double = MIN_ELIGIBLE_THRESHOLD,
) {
    private val normalizedLevenshtein = NormalizedLevenshtein()

    protected abstract fun getKey(result: T): Any

    protected abstract fun getTitles(result: T): List<String>

    /** Searches the first of [titles], comparing the results to all of them. */
    protected suspend fun regularSearch(searchAction: SearchAction<T>, titles: List<String>): T? {
        return baseSearch(searchAction, titles.take(1)) { getSimilarity(getTitles(it), titles) }
    }

    /** Searches each of [titles], then parts of the first one. */
    protected suspend fun deepSearch(searchAction: SearchAction<T>, titles: List<String>): T? {
        // KMK --> as they are and cleaned, since either may have a group or a language in brackets
        val cleanedTitles = titles.map(::cleanDeepSearchTitle)
        val calculateSimilarity = { result: T ->
            val resultTitles = getTitles(result)
            maxOf(
                getSimilarity(resultTitles, titles),
                getSimilarity(resultTitles.map(::cleanDeepSearchTitle), cleanedTitles),
            )
        }
        // KMK <--
        if (titles.size > 1) {
            baseSearch(searchAction, titles.take(MAX_TITLE_SEARCHES), calculateSimilarity)?.let { return it }
        }

        return baseSearch(searchAction, getDeepSearchQueries(cleanedTitles.first()), calculateSimilarity)
    }

    private suspend fun baseSearch(
        searchAction: SearchAction<T>,
        queries: List<String>,
        calculateSimilarity: (T) -> Double,
    ): T? {
        val searches = coroutineScope {
            queries
                .map { query ->
                    async(Dispatchers.Default) {
                        try {
                            val builtQuery = "$query ${extraSearchParams.orEmpty()}".trim()
                            Result.success(searchAction(/* KMK --> */ builtQuery.sanitize() /* KMK <-- */))
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Throwable) {
                            Result.failure(e)
                        }
                    }
                }
                .awaitAll()
        }
        // KMK --> one failed query doesn't lose the others' results, but a source that only fails isn't "not found"
        if (searches.isNotEmpty() && searches.all { it.isFailure }) searches.first().getOrThrow()
        // KMK <--
        val results = searches.flatMap { it.getOrDefault(emptyList()) }
        if (queries.size == 1 && results.size == 1) return results.first()

        // A result that several queries find is more likely the right one
        return results
            .groupBy { getKey(it) }
            .values
            .map { matches -> matches to calculateSimilarity(matches.first()) }
            .filter { (_, similarity) -> similarity >= eligibleThreshold }
            .maxByOrNull { (matches, similarity) -> 1 - (1 - similarity).pow(matches.size) }
            ?.let { (matches, _) -> matches.first() }
    }

    private fun getSimilarity(resultTitles: List<String>, titles: List<String>): Double {
        return titles.maxOf { title ->
            resultTitles.maxOf { normalizedLevenshtein.similarity(title.lowercase(), it.lowercase()) }
        }
    }

    private fun cleanDeepSearchTitle(title: String): String {
        val preTitle = title.lowercase(Locale.getDefault())

        // Remove text in brackets
        var cleanedTitle = removeTextInBrackets(preTitle, true)
        if (cleanedTitle.length <= 5) { // Title is suspiciously short, try parsing it backwards
            cleanedTitle = removeTextInBrackets(preTitle, false)
        }

        // Strip chapter reference RU
        cleanedTitle = cleanedTitle.replace(chapterRefCyrillicRegexp, " ").trim()

        // Strip non-special characters
        val cleanedTitleEng = cleanedTitle.replace(titleRegex, " ")

        // Do not strip foreign language letters if cleanedTitle is too short
        cleanedTitle = if (cleanedTitleEng.count { it.isLetterOrDigit() } <= 5) {
            cleanedTitle.replace(titleCyrillicRegex, " ")
        } else {
            cleanedTitleEng
        }

        // Strip splitters and consecutive spaces
        cleanedTitle = cleanedTitle.trim().replace(" - ", " ").replace(consecutiveSpacesRegex, " ").trim()

        return cleanedTitle.ifEmpty { title }
    }

    private fun removeTextInBrackets(text: String, readForward: Boolean): String {
        val openingChars = if (readForward) "([<{" else ")]}>"
        val closingChars = if (readForward) ")]}>" else "([<{"
        var depth = 0

        // KMK -->
        val result = buildString {
            for (char in (if (readForward) text else text.reversed())) {
                when {
                    char in openingChars -> depth++
                    char in closingChars && depth > 0 -> {
                        depth-- // Avoid depth going negative on mismatched closing
                        // Unmatched closing bracket (depth = 0) -> treat as normal text
                    }
                    else -> if (depth == 0) {
                        append(char)
                    }
                }
            }
        }
        // If reading backward, the result is reversed
        return if (readForward) result else result.reversed()
        // KMK <--
    }

    private fun getDeepSearchQueries(cleanedTitle: String): List<String> {
        val splitCleanedTitle = cleanedTitle.split(" ")
        val splitSortedByLargest = splitCleanedTitle.sortedByDescending { it.length }

        if (splitCleanedTitle.isEmpty()) {
            return emptyList()
        }

        // Search cleaned title
        // Search two largest words
        // Search largest word
        // Search first two words
        // Search first word
        val searchQueries = listOf(
            listOf(cleanedTitle),
            splitSortedByLargest.take(2),
            splitSortedByLargest.take(1),
            splitCleanedTitle.take(2),
            splitCleanedTitle.take(1),
        )

        return searchQueries
            .map { it.joinToString(" ").trim() }
            .distinct()
    }

    companion object {
        const val MIN_ELIGIBLE_THRESHOLD = 0.5
        private const val MAX_TITLE_SEARCHES = 10

        private val titleRegex = Regex("[^a-zA-Z0-9- ]")
        private val titleCyrillicRegex = Regex("[^\\p{L}0-9- ]")
        private val consecutiveSpacesRegex = Regex(" +")
        private val chapterRefCyrillicRegexp = Regex("""((- часть|- глава) \d*)""")
    }
}
