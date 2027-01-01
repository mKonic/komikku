package eu.kanade.tachiyomi.util.chapter

import tachiyomi.domain.chapter.model.Chapter

/**
 * Returns a copy of the list with duplicate chapters removed.
 *
 * Only chapters adjacent in the list count as duplicates. Sources that split a series into seasons
 * reuse chapter numbers across them, and grouping every chapter with the same number collapsed
 * whole seasons into one, which sent the reader jumping back (mihonapp/mihon#3623).
 */
fun List<Chapter>.removeDuplicates(currentChapter: Chapter): List<Chapter> {
    fun Chapter.priority() = when {
        id == currentChapter.id -> 2
        scanlator == currentChapter.scanlator -> 1
        else -> 0
    }

    // KMK --> a chapter without a recognized number is its own entry, and one without a volume only joins a group whose
    // chapters are all the same as it: volume 1, unknown, volume 2 is not one chapter
    val groups = mutableListOf<MutableList<Chapter>>()
    forEach { chapter ->
        val group = groups.lastOrNull()?.takeIf { members -> members.all { it.isDuplicateOf(chapter) } }
        if (group != null) group += chapter else groups += mutableListOf(chapter)
    }
    return groups.map { chapters -> chapters.maxBy { it.priority() } }
    // KMK <--
}
