package com.pancoast.storystudio.data

import android.content.Context
import com.pancoast.storystudio.model.*
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

object StoryRepository {

    private val vault = mutableListOf<Story>()
    private var storageFile: File? = null
    private var initialized = false

    init {
        resetDefaults()
    }

    private fun resetDefaults() {
        vault.clear()
        vault.add(createKittyMaidStory())
        vault.add(createMarshmallowMoonStory())
        vault.addAll(ImportedGeminiStories.getStories())
    }

    fun init(context: Context) {
        if (initialized) return
        initialized = true
        storageFile = File(context.filesDir, "custom_stories.json")
        loadSavedStories()
    }

    fun getAllStories(): List<Story> = vault.toList()

    fun getStoryById(id: String): Story? = vault.find { it.id == id }

    fun addStory(story: Story) {
        vault.removeAll { it.id == story.id }
        vault.add(0, story)
        persistCustomStories()
    }

    private fun persistCustomStories() {
        val file = storageFile ?: return
        val builtInIds = setOf(
            "kitty-maid-forgiven-dino",
            "marshmallow-moon-mission"
        ) + ImportedGeminiStories.getStories().map { it.id }.toSet()

        val custom = vault.filterNot { builtInIds.contains(it.id) }
        try {
            val arr = JSONArray()
            custom.forEach { s -> arr.put(storyToJson(s)) }
            file.writeText(arr.toString())
        } catch (_: Exception) {}
    }

    private fun loadSavedStories() {
        val file = storageFile ?: return
        if (!file.exists()) return
        try {
            val arr = JSONArray(file.readText())
            for (i in arr.length() - 1 downTo 0) {
                val story = jsonToStory(arr.getJSONObject(i))
                if (vault.none { it.id == story.id }) {
                    vault.add(0, story)
                }
            }
        } catch (_: Exception) {}
    }

    private fun storyToJson(s: Story): JSONObject = JSONObject().apply {
        put("id", s.id)
        put("title", s.title)
        put("createdDate", s.createdDate)
        put("contributors", JSONArray(s.contributors))
        put("themes", JSONArray(s.themes))
        put("moral", s.moral)
        put("videoFileName", s.videoFileName ?: JSONObject.NULL)
        put("characters", JSONArray().apply {
            s.characters.forEach { c ->
                put(JSONObject().apply {
                    put("name", c.name)
                    put("role", c.role)
                    put("actor", c.actor)
                    put("emoji", c.emoji)
                    put("voiceTip", c.voiceTip)
                })
            }
        })
        put("chapters", JSONArray().apply {
            s.chapters.forEach { ch ->
                put(JSONObject().apply {
                    put("heading", ch.heading)
                    put("text", ch.text)
                })
            }
        })
        put("scriptLines", JSONArray().apply {
            s.scriptLines.forEach { l ->
                put(JSONObject().apply {
                    put("speaker", l.speaker)
                    put("cue", l.cue)
                    put("line", l.line)
                    put("actorBadge", l.actorBadge)
                    put("soundEffect", l.soundEffect ?: JSONObject.NULL)
                })
            }
        })
    }

    private fun jsonToStory(obj: JSONObject): Story {
        fun JSONArray.toStringList(): List<String> =
            List(length()) { idx -> optString(idx) }.filter { it.isNotEmpty() }

        val charsArr = obj.optJSONArray("characters") ?: JSONArray()
        val characters = List(charsArr.length()) { i ->
            val c = charsArr.getJSONObject(i)
            StoryCharacter(
                name = c.optString("name"),
                role = c.optString("role"),
                actor = c.optString("actor"),
                emoji = c.optString("emoji"),
                voiceTip = c.optString("voiceTip")
            )
        }
        val chArr = obj.optJSONArray("chapters") ?: JSONArray()
        val chapters = List(chArr.length()) { i ->
            val ch = chArr.getJSONObject(i)
            StoryChapter(heading = ch.optString("heading"), text = ch.optString("text"))
        }
        val scArr = obj.optJSONArray("scriptLines") ?: JSONArray()
        val scriptLines = List(scArr.length()) { i ->
            val l = scArr.getJSONObject(i)
            StoryScriptLineFallback(l)
        }
        val videoRaw = if (obj.isNull("videoFileName")) null else obj.optString("videoFileName").takeIf { it.isNotBlank() }

        return Story(
            id = obj.optString("id"),
            title = obj.optString("title"),
            createdDate = obj.optString("createdDate"),
            contributors = (obj.optJSONArray("contributors") ?: JSONArray()).toStringList(),
            themes = (obj.optJSONArray("themes") ?: JSONArray()).toStringList(),
            moral = obj.optString("moral"),
            characters = characters,
            chapters = chapters,
            scriptLines = scriptLines,
            videoFileName = videoRaw
        )
    }

    private fun StoryScriptLineFallback(l: JSONObject): ScriptLine {
        val sfx = if (l.isNull("soundEffect")) null else l.optString("soundEffect").takeIf { it.isNotBlank() }
        return ScriptLine(
            speaker = l.optString("speaker"),
            cue = l.optString("cue"),
            line = l.optString("line"),
            actorBadge = l.optString("actorBadge"),
            soundEffect = sfx
        )
    }

    private fun createKittyMaidStory(): Story {
        return Story(
            id = "kitty-maid-forgiven-dino",
            title = "The Kitty Maid, the Vet Slide, and the Forgiven Dinosaur",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Norah (7)", "Jesse (5)", "Theo (4)", "Ellie (1)", "Uncle Paul"),
            themes = listOf("Zoo Vet Clinic", "Kitty Maid & Animals", "Apples & Bananas", "Giant Slide", "Forgiveness"),
            moral = "Forgiveness turns scary mistakes into brand-new friendships.",
            characters = listOf(
                StoryCharacter("Mittens the Kitty Maid", "Tidy orange kitten wearing a white felt apron and duster", "Norah (7)", "🐱", "Prim, polite, and purry ('Meow-velous!')"),
                StoryCharacter("Barnaby the Baby Dog", "Floppy-eared clay puppy with oversized paws", "Jesse (5)", "🐶", "Bouncy, cheerful puppy bark ('Hi! Hi! Arf!')"),
                StoryCharacter("Gigi the Baby Giraffe", "Wobbly, long-necked spotted yellow giraffe", "Theo (4) & Ellie (1)", "🦒", "Sweet, giggly, reaching high ('Wheee! Up high!')"),
                StoryCharacter("Rexy the Dinosaur", "Towering emerald-green T-Rex with a sore toe", "Uncle Paul", "🦖", "Huge booming roar, then bashful gentle giant"),
                StoryCharacter("Dr. Paws / Narrator", "Warm clinic keeper and storyteller", "Family Narrator", "📖", "Warm, cozy bedtime voice")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: Busy Morning at the Zoo Vet Clinic",
                    text = "Inside the cozy tabletop Zoo Vet Clinic, everything was sculpted out of soft, colorful clay. Mittens the Kitty Maid adjusted her tiny white felt apron and fluffed the examine-table pillows with her feather duster. She had just stacked a shiny red clay apple and a big bunch of yellow clay bananas in the snack basket for the patients.\n\nTrot-trot-squish! In bounced Barnaby the Baby Dog, his little clay ears flopping happily. He trotted right up to Mittens, wagged his whole tail, and yipped, 'Hi, Kitty Maid! Hi!'\n\nMittens purred and curtsied. 'Why, hello there, little puppy!' Just outside the clinic door, in the sunny Zoo Play Yard, stood Gigi the Baby Giraffe right next to a bright blue twisty slide. Gigi stretched her spotted neck, tapped her hooves, and called out, 'Up! Up! Let's go up the slide!'"
                ),
                StoryChapter(
                    heading = "Chapter 2: The Terrifying Dinosaur and the Squished Snack",
                    text = "Barnaby the Baby Dog, Mittens the Kitty Maid, and Gigi the Baby Giraffe were just taking turns climbing UP, UP, UP the ladder and whooshing down the big zoo slide when the ground began to shake. THUMP... THUMP... CRUNCH!\n\nA shadow fell over the Zoo Vet Clinic. Standing by the gate was Rexy—a gigantic, towering green dinosaur with rows of pointy white clay teeth and a booming 'ROOOOOOAR!' Everybody froze! He looked terrifying!\n\nWorse yet, as Rexy took a clumsy step into the clinic yard, his giant tail accidentally bumped the snack table—SPLAT! Theo's shiny red apple rolled into the mud, and the sweet yellow bananas were squished flat against the bottom of the slide. Mittens gasped, holding her feather duster. 'My clean clinic floor! And our apple and bananas!'"
                ),
                StoryChapter(
                    heading = "Chapter 3: Getting to Know Rexy & The Power of Forgiveness",
                    text = "Everyone hid behind Gigi the Baby Giraffe—until they noticed a big clay tear rolling down the terrifying dinosaur's cheek. Rexy sat down with a soft plop and held up his giant green foot. Stuck right in his big toe was a tiny prickly pinecone.\n\n'I'm so sorry I roared and squished your apple and bananas,' Rexy whimpered in a surprisingly gentle voice. 'My toe hurt so much I came to the vet, and my tail is just too big!'\n\nMittens the Kitty Maid looked at Barnaby and Gigi. Her heart softened. 'Everyone makes mistakes when they are hurting or clumsy,' Mittens said kindly. 'We forgive you, Rexy!' Using her soft duster and a tiny vet bandage, Mittens gently popped the pinecone out of Rexy's toe. Barnaby licked Rexy's nose and said, 'Hi, dinosaur!' And inside the clinic stood an extra basket with one more crisp red apple and three fresh bananas to share!"
                ),
                StoryChapter(
                    heading = "Chapter 4: Up the Zoo Slide and Cozy Goodnight",
                    text = "Once everyone got to know Rexy, he wasn't terrifying at all—he was the best helper at the whole Zoo Vet Clinic! Whenever the little animals wanted to go on the slide, Rexy lowered his gentle head and lifted Barnaby, Mittens, and Gigi—'UP! UP! UP!'—right to the very top of the slide.\n\n'Wheeeeee!' they giggled, sliding down onto a soft pile of mossy pillows while munching their sweet apple slices and bananas. As the golden fairy lanterns around the zoo clinic dimmed to a sleepy glow, Rexy curled his big green tail like a warm blanket around his new friends. Forgiven, happy, and full of fruit snacks, the kitty maid, the baby dog, the baby giraffe, and the big friendly dinosaur let out four cozy yawns and drifted fast asleep."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "warm, cozy storyteller voice", "Welcome to the Claymation Zoo Vet Clinic! The lanterns are glowing, and Mittens the Kitty Maid is tidying up the snack table.", "Family Narrator"),
                ScriptLine("MITTENS THE KITTY MAID", "dusting with feather duster, purring proudly", "Purr-fect! One shiny red apple and a bunch of yellow bananas, all neat and tidy for our zoo patients today!", "Norah (7)"),
                ScriptLine("BARNABY THE BABY DOG", "bouncing in with floppy ears and wagging tail", "Arf! Arf! Hi, Kitty Maid! Hi! Can we play with the baby giraffe?", "Jesse (5)"),
                ScriptLine("GIGI THE BABY GIRAFFE", "peeking through the window, pointing high", "Hi Puppy! Hi Kitty Maid! Come to the zoo yard! Look at the big slide! Up! Up! Up!", "Theo (4) & Ellie (1)"),
                ScriptLine("MITTENS THE KITTY MAID", "giggling and smoothing apron", "Meow-velous idea! Let's climb UP the ladder and slide down together!", "Norah (7)"),
                ScriptLine("NARRATOR", "heavy stomping sounds", "Suddenly, the clay trees shook! A gigantic, terrifying green dinosaur stomped into the vet clinic yard!", "Family Narrator", "[THUMP! THUMP!]"),
                ScriptLine("REXY THE DINOSAUR", "super loud roar at first, then tripping over tail", "ROOOOOOOAR! Watch out below—WHOOPSIE-DAISY! [SPLAT!]", "Uncle Paul", "[ROOOAR!]"),
                ScriptLine("BARNABY THE BABY DOG", "hiding behind giraffe, wide eyes", "Yikes! That dinosaur is HUGE! And oh no—his tail squished our apple and bananas on the slide!", "Jesse (5)"),
                ScriptLine("REXY THE DINOSAUR", "sniffing sadly, holding up big green foot", "Aw, crunch-berries... I didn't mean to be scary or squish your bananas. I came to the vet because I stepped on a pokey pinecone, and it made me roar! Will you ever forgive me?", "Uncle Paul"),
                ScriptLine("MITTENS THE KITTY MAID", "stepping forward kindly with a vet bandage", "Of course we forgive you, Rexy! Accidents happen, and friends always forgive. Hold still—let's fix that dinosaur toe!", "Norah (7)"),
                ScriptLine("GIGI THE BABY GIRAFFE", "cheering, bringing out fresh snack basket", "Hooray! Your toe is all better! And look, we have extra apples and bananas to share! Rexy, can you help us go UP?", "Theo (4) & Ellie (1)"),
                ScriptLine("REXY THE DINOSAUR", "beaming with friendly grin, lifting everyone gently", "Hold on tight, little buddies! Dinosaur Elevator going UP! UP! UP to the top of the slide!", "Uncle Paul"),
                ScriptLine("ALL TOGETHER", "sliding down with hands high, yawning sleepily", "WHEEEEEEE! Thank you, Rexy! We forgive you—goodnight, Zoo Vet Clinic!", "All Cast", "[WHEEE!]")
            ),
            videoFileName = "03_the_kitty_maid_and_the_forgiven_dinosaur_claymation.mp4"
        )
    }

    private fun createMarshmallowMoonStory(): Story {
        return Story(
            id = "marshmallow-moon-mission",
            title = "Episode 1: The Great Claymation Marshmallow Moon Mission",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Nieces & Nephews", "Theo", "Ellie", "Uncle Paul"),
            themes = listOf("Stop-Motion Claymation", "Space Adventure", "Marshmallow Moon", "Teamwork"),
            moral = "Teamwork and listening turn big wobbly missions into cozy bedtime victories.",
            characters = listOf(
                StoryCharacter("Captain Barnaby", "Tiny blue clay triceratops with a colander space helmet", "Theo & Jesse", "🦕", "Booming but squeaky brave space hero"),
                StoryCharacter("Professor Pip", "Clever clay squirrel with spectacles and a felt toolbelt", "Norah", "🐿️", "Fast, giggly chattering and calculating buttons"),
                StoryCharacter("Giggling Moon Dinosaur", "Soft pink clay dinosaur living on the marshmallow moon", "Ellie", "🦖", "Giggles and offers squishy moon marshmallow pillows"),
                StoryCharacter("Mission Control", "The cozy bedroom base on Pillow Mountain", "Uncle Paul", "🚀", "Calm astronaut radio voice")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: Liftoff from Pillow Mountain",
                    text = "On a sturdy wooden table inside a bedroom fast asleep, a tiny red clay rocket ship rested on top of Pillow Mountain. Captain Barnaby adjusted his shiny metal colander helmet, and Professor Pip tightened his miniature felt toolbelt.\n\n'Check the peanut butter thrusters!' called Captain Barnaby. 'Are all the buttons ready for liftoff?' With three big squishes and a cloud of cotton-ball smoke, the rocket zoomed UP toward the glowing ceiling stars!"
                ),
                StoryChapter(
                    heading = "Chapter 2: The Crater of Giggling Stars",
                    text = "Out the circular rocket window, the moon looked like a gigantic, toasted marshmallow. As the landing feet made a soft *squish* into the surface, out popped a pink clay dinosaur covered in sparkly sugar dust!\n\n'Welcome to the Marshmallow Moon!' giggled the dinosaur, bouncing on marshmallow craters like a trampoline. 'Did you come for bedtime snacks?'"
                ),
                StoryChapter(
                    heading = "Chapter 3: The Cozy Starlight Landing",
                    text = "Together, Captain Barnaby, Professor Pip, and the Giggling Moon Dinosaur shared warm marshmallow moon pies under the soft twinkle of hanging button stars. As the rocket engine hummed a gentle lullaby, their eyelids grew heavier and heavier. Safe on Pillow Mountain, they tucked in for sweet dreams."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "warm, mysterious space voice", "Deep in the bedroom, atop Pillow Mountain, the Claymation Space Mission was ready to launch!", "Uncle Paul"),
                ScriptLine("CAPTAIN BARNABY", "proudly pointing colander helmet upward", "Peanut butter thrusters primed! 3... 2... 1... BLAST OFF!", "Theo & Jesse", "[BLAST OFF!]"),
                ScriptLine("PROFESSOR PIP", "spinning gauges and giggling", "Look out the window! The moon is made of fluffy marshmallows! Prepare for squishy landing!", "Norah", "[SQUISH!]"),
                ScriptLine("GIGGLING MOON DINO", "bouncing like a trampoline", "Giggle-giggle! Welcome to the moon! Who wants a bedtime marshmallow hug?", "Ellie"),
                ScriptLine("ALL TOGETHER", "snuggling into moon pillows, yawning", "Mission accomplished! Goodnight, space explorers!", "All Cast")
            )
        )
    }

    fun buildNewStory(
        selectedKids: List<String>,
        setting: String,
        heroName: String,
        heroEmoji: String,
        obstacle: String,
        moral: String
    ): Story {
        val todayStr = SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date())
        val storyTitle = "The $heroName and the $obstacle"

        val chapters = listOf(
            StoryChapter(
                heading = "Chapter 1: Adventure at the $setting",
                text = "Once upon a cozy tabletop at the $setting, everything was hand-sculpted out of soft, tactile clay. $heroName stepped out onto the miniature scene, ready for a brand-new day with ${selectedKids.joinToString(", ")}. The practical fairy lanterns glowed with warm golden light, and the air smelled like sweet cinnamon."
            ),
            StoryChapter(
                heading = "Chapter 2: The Trouble with $obstacle",
                text = "Everything was going wonderfully until—WHOOSH! Suddenly, $obstacle appeared right in the middle of the path! Everyone stopped in their tracks. How in the world could $heroName and the team solve such a silly, unexpected obstacle?"
            ),
            StoryChapter(
                heading = "Chapter 3: Teamwork & $moral",
                text = "That's when ${selectedKids.firstOrNull() ?: "the heroes"} had a brilliant idea! By remembering $moral, everyone worked together. With a gentle squish, a soft tap, and a lot of giggles, the obstacle was cleared!"
            ),
            StoryChapter(
                heading = "Chapter 4: Cozy Bedtime Goodnight",
                text = "Tired from their magnificent adventure at the $setting, $heroName and all the little clay buddies gathered around a cozy felt campfire. The hanging button stars twinkled softly above. Full of joy and peaceful thoughts of $moral, everyone let out a giant yawn and snuggled fast asleep."
            )
        )

        val scriptLines = listOf(
            ScriptLine("NARRATOR", "warm storyteller voice", "Our scene opens at the $setting, where $heroName is setting out on an exciting adventure!", "Family Narrator"),
            ScriptLine(heroName.uppercase(), "brave, cheerful voice", "Look ahead, everyone! We have a big adventure waiting for us at the $setting!", selectedKids.getOrNull(0) ?: "Hero"),
            ScriptLine("NARRATOR", "dramatic gasp sound", "Suddenly, $obstacle appeared right in front of them!", "Family Narrator", "[GASP!]"),
            ScriptLine("TEAM BUDDY", "pointing with wide eyes", "Oh no! Look at that $obstacle! What should we do?", selectedKids.getOrNull(1) ?: "Buddy"),
            ScriptLine(heroName.uppercase(), "smiling kindly", "Don't worry! If we remember $moral, we can solve this together!", selectedKids.getOrNull(0) ?: "Hero"),
            ScriptLine("ALL TOGETHER", "cheering and high-fiving", "Hooray! We solved it! Goodnight, $setting!", "All Cast", "[CHEER!]")
        )

        val newStory = Story(
            id = UUID.randomUUID().toString(),
            title = storyTitle,
            createdDate = todayStr,
            contributors = selectedKids,
            themes = listOf(setting, heroName, obstacle, moral),
            moral = moral,
            characters = listOf(
                StoryCharacter(heroName, "Our brave clay hero", selectedKids.getOrNull(0) ?: "Lead", heroEmoji, "Warm, cheerful, and creative voice"),
                StoryCharacter("Team Buddy", "Loyal helper and sidekick", selectedKids.getOrNull(1) ?: "Sidekick", "⭐", "Fast, giggly, excited voice"),
                StoryCharacter("Storyteller", "Narrates the tabletop claymation adventure", "Uncle Paul", "📖", "Warm, soothing bedtime voice")
            ),
            chapters = chapters,
            scriptLines = scriptLines
        )

        addStory(newStory)
        return newStory
    }
}
