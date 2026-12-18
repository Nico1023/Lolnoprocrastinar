package com.procrastilearn.app.data.ankidroid

object AnkiDroidStudyConfig {
    val onlyDecks = listOf("*HPLC*")
    val excludedDecks = listOf("Musica que me gusta")
    val excludedNoteTypes = listOf("Image Occlusion Enhanced", "Oclusión de imagen")
    const val NEW_CANDIDATES_TO_RENDER = 15
    const val REVIEW_CANDIDATES_TO_RENDER = 15

    fun searchFilter(): String =
        buildList {
            if (onlyDecks.isNotEmpty()) {
                add(onlyDecks.joinToString(" OR ", prefix = "(", postfix = ")") { "\"deck:$it\"" })
            }
            excludedDecks.forEach { add("-\"deck:$it\"") }
            excludedNoteTypes.forEach { add("-\"note:$it\"") }
            add("-is:suspended")
            add("-is:buried")
        }.joinToString(" ")
}
