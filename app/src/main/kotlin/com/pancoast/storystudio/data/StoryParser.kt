package com.pancoast.storystudio.data

import com.pancoast.storystudio.model.ScriptLine
import com.pancoast.storystudio.model.Story
import com.pancoast.storystudio.model.StoryChapter
import com.pancoast.storystudio.model.StoryCharacter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

object StoryParser {

    fun parseRawGeminiText(rawText: String): Story {
        val lines = rawText.lines().map { it.trim() }.filter { it.isNotEmpty() }
        val todayStr = SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date())

        var title = "Imported Gemini Bedtime Story"
        val chapters = mutableListOf<StoryChapter>()
        val scriptLines = mutableListOf<ScriptLine>()
        val characters = mutableListOf<StoryCharacter>()

        // Find title
        for (line in lines) {
            val clean = line.replace("#", "").replace("*", "").trim()
            if (clean.length in 5..80 && !clean.startsWith("Chapter") && !clean.startsWith("Created") && !clean.startsWith("Story")) {
                title = clean
                break
            }
        }

        // Parse chapters and script lines
        var currentChapterHeading = "Chapter 1: The Adventure Begins"
        val currentChapterText = StringBuilder()

        var isInScriptMode = false

        for (line in lines) {
            val lower = line.lowercase()
            if (lower.contains("table-read") || lower.contains("script") || lower.contains("part 2")) {
                isInScriptMode = true
                if (currentChapterText.isNotEmpty()) {
                    chapters.add(StoryChapter(currentChapterHeading, currentChapterText.toString().trim()))
                    currentChapterText.clear()
                }
                continue
            }

            if (!isInScriptMode) {
                if (line.startsWith("#") && lower.contains("chapter") || line.startsWith("Chapter")) {
                    if (currentChapterText.isNotEmpty()) {
                        chapters.add(StoryChapter(currentChapterHeading, currentChapterText.toString().trim()))
                        currentChapterText.clear()
                    }
                    currentChapterHeading = line.replace("#", "").replace("*", "").trim()
                } else if (!line.startsWith("#") && !line.startsWith("**Story Creators")) {
                    currentChapterText.append(line).append("\n\n")
                }
            } else {
                // In script mode: look for "SPEAKER [cue]: Line" or "**SPEAKER:** Line"
                if (line.contains(":") && !line.startsWith("http")) {
                    val parts = line.split(":", limit = 2)
                    var speakerRaw = parts[0].replace("*", "").replace("#", "").trim()
                    var cue = ""
                    if (speakerRaw.contains("[") && speakerRaw.contains("]")) {
                        val sStart = speakerRaw.indexOf("[")
                        val sEnd = speakerRaw.indexOf("]")
                        cue = speakerRaw.substring(sStart + 1, sEnd).trim()
                        speakerRaw = speakerRaw.substring(0, sStart).trim()
                    }
                    val spoken = parts[1].replace("\"", "").replace("*", "").trim()

                    if (speakerRaw.length in 2..30 && spoken.isNotEmpty()) {
                        scriptLines.add(
                            ScriptLine(
                                speaker = speakerRaw.uppercase(),
                                cue = cue,
                                line = spoken,
                                actorBadge = "Cast"
                            )
                        )
                    }
                }
            }
        }

        if (currentChapterText.isNotEmpty()) {
            chapters.add(StoryChapter(currentChapterHeading, currentChapterText.toString().trim()))
        }

        if (chapters.isEmpty()) {
            chapters.add(StoryChapter("Chapter 1: Bedtime Story", rawText.trim()))
        }

        if (scriptLines.isEmpty()) {
            // Fallback script line so acting view still works
            scriptLines.add(
                ScriptLine(
                    speaker = "STORYTELLER",
                    cue = "warm bedtime voice",
                    line = "Once upon a time, a wonderful bedtime adventure took place...",
                    actorBadge = "Uncle Paul"
                )
            )
        }

        val story = Story(
            id = UUID.randomUUID().toString(),
            title = title,
            createdDate = todayStr,
            contributors = listOf("Norah", "Jesse", "Theo", "Ellie", "Uncle Paul"),
            themes = listOf("Gemini Import", "Bedtime Story"),
            moral = "Sweet dreams and cozy bedtime adventures.",
            characters = characters.ifEmpty {
                listOf(
                    StoryCharacter("Storyteller", "Narrator", "Uncle Paul", "📖", "Warm bedtime voice")
                )
            },
            chapters = chapters,
            scriptLines = scriptLines
        )

        StoryRepository.addStory(story)
        return story
    }
}
