package eu.kanade.presentation.manga.components

import android.icu.text.CompactDecimalFormat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import eu.kanade.tachiyomi.util.system.LocaleHelper
import eu.kanade.tachiyomi.util.system.copyToClipboard
import eu.kanade.tachiyomi.util.system.openInBrowser
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.roundedfilled.Star
import tachiyomi.domain.manga.model.ContentRating
import tachiyomi.domain.manga.model.ExternalLink
import tachiyomi.domain.manga.model.MangaDetails
import tachiyomi.domain.manga.model.MangaRating
import tachiyomi.i18n.MR
import tachiyomi.i18n.kmk.KMR
import tachiyomi.presentation.core.components.material.padding
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.util.clickableNoIndication
import tachiyomi.presentation.core.util.secondaryItemAlpha
import java.util.Locale

/** The source's rating, as a row of the entry's header. */
@Composable
internal fun MangaRatingRow(
    rating: MangaRating,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.secondaryItemAlpha(),
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.padding.extraSmall),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = MaterialSymbols.RoundedFilled.Star,
            contentDescription = stringResource(KMR.strings.source_rating),
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = buildString {
                append(formatRating(rating.score))
                rating.votes?.let { append(" (${formatCount(it.toLong())})") }
            },
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

/** What the source tells about an entry beyond its description and tags. Nothing is shown for what it left out. */
@Composable
internal fun MangaDetailsInfo(
    details: MangaDetails,
    pureDarkMode: Boolean,
    onSearch: (query: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.padding.small),
    ) {
        if (details.altTitles.isNotEmpty()) {
            DetailsSection(stringResource(KMR.strings.source_alt_titles)) {
                details.altTitles.forEach { title ->
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.clickableNoIndication(
                            onLongClick = { context.copyToClipboard(title, title) },
                            onClick = { onSearch(title) },
                        ),
                    )
                }
            }
        }

        val rows = buildList {
            details.contentRating?.let {
                add(stringResource(KMR.strings.source_content_rating) to stringResource(it.titleRes))
            }
            details.language?.let { add(stringResource(KMR.strings.source_language) to languageName(it)) }
            details.originalLanguage?.let {
                add(stringResource(KMR.strings.source_original_language) to languageName(it))
            }
            details.stats.views?.let { add(stringResource(KMR.strings.source_views) to formatCount(it)) }
            details.stats.likes?.let { add(stringResource(KMR.strings.source_likes) to formatCount(it)) }
            details.stats.followers?.let { add(stringResource(KMR.strings.source_followers) to formatCount(it)) }
            details.extraInfo.forEach { add(it.label to it.value) }
        }
        if (rows.isNotEmpty()) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.padding.large),
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.padding.small),
            ) {
                rows.forEach { (label, value) ->
                    DetailsSection(label) {
                        Text(
                            text = value,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.clickableNoIndication(
                                onLongClick = { context.copyToClipboard(value, value) },
                                onClick = {},
                            ),
                        )
                    }
                }
            }
        }

        val links = remember(details.externalLinks) { details.externalLinks.filter { it.isWebLink() } }
        if (links.isNotEmpty()) {
            DetailsSection(stringResource(KMR.strings.source_links)) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(MaterialTheme.padding.extraSmall)) {
                    links.forEach { link ->
                        TagsChip(
                            modifier = DefaultTagChipModifier,
                            text = link.displayName(),
                            onClick = { context.openInBrowser(link.url) },
                            pureDarkMode = pureDarkMode,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailsSection(label: String, content: @Composable () -> Unit) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.secondaryItemAlpha(),
        )
        content()
    }
}

/** Whether [MangaDetailsInfo] has anything to show. The rating is in the header and the banner behind it. */
internal fun MangaDetails.hasInfo(): Boolean = altTitles.isNotEmpty() ||
    contentRating != null ||
    language != null ||
    originalLanguage != null ||
    stats.views != null ||
    stats.likes != null ||
    stats.followers != null ||
    extraInfo.isNotEmpty() ||
    externalLinks.any { it.isWebLink() }

private val ContentRating.titleRes
    get() = when (this) {
        ContentRating.Everyone -> MR.strings.content_rating_everyone
        ContentRating.Teen -> MR.strings.content_rating_teen
        ContentRating.Mature -> MR.strings.content_rating_mature
        ContentRating.Adults -> MR.strings.content_rating_adults
    }

@Composable
private fun languageName(tag: String): String = when (tag) {
    "mul" -> stringResource(MR.strings.multi_lang)
    "und" -> stringResource(MR.strings.unknown)
    else -> LocaleHelper.getDisplayName(tag)
}

// The url comes from the extension, and opening it goes to whatever app takes its scheme
private fun ExternalLink.isWebLink(): Boolean =
    url.startsWith("https://", ignoreCase = true) || url.startsWith("http://", ignoreCase = true)

private fun ExternalLink.displayName(): String {
    val name = label.ifBlank { url.toUri().host?.removePrefix("www.") ?: url }
    return language?.let { "$name (${LocaleHelper.getShortDisplayName(it).uppercase(Locale.ROOT)})" } ?: name
}

/** [score] is from 0 to 100, shown out of 10. */
internal fun formatRating(score: Int): String =
    if (score % 10 == 0) "${score / 10}" else String.format(Locale.getDefault(), "%.1f", score / 10.0)

private fun formatCount(count: Long): String =
    CompactDecimalFormat.getInstance(Locale.getDefault(), CompactDecimalFormat.CompactStyle.SHORT).format(count)
