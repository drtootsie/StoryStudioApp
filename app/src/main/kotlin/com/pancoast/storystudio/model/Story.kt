package com.pancoast.storystudio.model

data class StoryCharacter(
    val name: String,
    val role: String,
    val actor: String,
    val emoji: String,
    val voiceTip: String
)

data class StoryChapter(
    val heading: String,
    val text: String
)

data class ScriptLine(
    val speaker: String,
    val cue: String,
    val line: String,
    val actorBadge: String = "",
    val soundEffect: String? = null
)

data class StoryScene(
    val sceneNumber: Int,
    val title: String,
    val caption: String,
    val prompt: String
)

data class Story(
    val id: String,
    val title: String,
    val createdDate: String,
    val contributors: List<String>,
    val themes: List<String>,
    val moral: String,
    val characters: List<StoryCharacter>,
    val chapters: List<StoryChapter>,
    val scriptLines: List<ScriptLine>,
    val scenes: List<StoryScene> = emptyList(),
    val videoFileName: String? = null
)
