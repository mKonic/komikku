package mihon.feature.migration.list.search

import eu.kanade.tachiyomi.source.Source
import eu.kanade.tachiyomi.source.model.SManga
import mihon.domain.manga.model.toDomainManga
import tachiyomi.domain.manga.model.Manga

class SmartSourceSearchEngine(extraSearchParams: String?) : BaseSmartSearchEngine<SManga>(extraSearchParams) {

    override fun getKey(result: SManga) = result.url

    override fun getTitles(result: SManga) = listOf(result.originalTitle) + result.altTitles

    suspend fun search(source: Source, manga: Manga, deepSearchMode: Boolean): Manga? {
        val titles = (listOf(manga.title, manga.ogTitle) + manga.details.altTitles).distinct()
        val result = if (deepSearchMode) {
            deepSearch(makeSearchAction(source), titles)
        } else {
            regularSearch(makeSearchAction(source), titles)
        }
        return result?.toDomainManga(source.id)
    }

    suspend fun deepSearch(source: Source, title: String): Manga? {
        return deepSearch(makeSearchAction(source), listOf(title))?.toDomainManga(source.id)
    }

    private fun makeSearchAction(source: Source): SearchAction<SManga> = { query ->
        source.getSearchManga(1, query, source.getFilterList()).mangas
    }
}
