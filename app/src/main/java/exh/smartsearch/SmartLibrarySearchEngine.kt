package exh.smartsearch

import mihon.feature.migration.list.search.BaseSmartSearchEngine
import tachiyomi.domain.library.model.LibraryManga

class SmartLibrarySearchEngine(
    extraSearchParams: String? = null,
) : BaseSmartSearchEngine<LibraryManga>(extraSearchParams, 0.7) {

    override fun getKey(result: LibraryManga) = result.id

    override fun getTitles(result: LibraryManga) = listOf(result.manga.ogTitle) + result.manga.details.altTitles

    suspend fun smartSearch(library: List<LibraryManga>, title: String): LibraryManga? =
        deepSearch(
            { query ->
                library.filter { entry -> getTitles(entry).any { it.contains(query, true) } }
            },
            listOf(title),
        )
}
