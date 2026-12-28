package com.pancoast.storystudio.data

import com.pancoast.storystudio.model.*

object ImportedGeminiStories {
    fun getStories(): List<Story> = listOf(
        Story(
            id = "gemini-dino-stickers",
            videoFileName = "01_dino_valley_sticker_expedition.mp4",
            title = "The Great Sticker Expedition of Dino-Valley",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Theo (4)", "Jess (5)", "Norah (7)", "Uncle Paul"),
            themes = listOf("Dino-Valley", "Triceratops Trike", "Diaper Backpack", "Singing Kitten Bear Bear", "Sweet Apples"),
            moral = "With great friends and sticky stickers, any wild adventure is safe and cozy.",
            characters = listOf(
                StoryCharacter("Theo & Trike", "Brave explorer riding a sticker-covered Triceratops", "Theo (4)", "🦕", "Brave dino rider"),
                StoryCharacter("Jess the Scout", "Explorer carrying the magical diaper backpack", "Jess (5)", "🎒", "Prepared scout with bear friends"),
                StoryCharacter("Norah & Bear Bear", "Gentle singer kitten with a red collar and bear charm", "Norah (7)", "🐱", "Sweet singing bedtime melody"),
                StoryCharacter("Narrator", "Campfire bedtime guide", "Family Narrator", "📖", "Warm and adventurous")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: Into Dino-Valley",
                    text = "Theo rode proudly atop Trike, his sticker-covered Triceratops, while Jess marched beside them with her magical diaper backpack and Norah carried Bear Bear, the gentle singing kitten with a bright red collar.\n\nAs they walked, a group of grumpy lizards started to giggle. \"A kitten with a teddy bear?\" they teased. \"Kittens aren't tough explorers!\" Bear Bear hugged her teddy bear tighter, but Norah knelt down and whispered, \"Don't listen to them, Bear Bear. You have a voice that can shake the stars.\""
                ),
                StoryChapter(
                    heading = "Chapter 2: The Sticky Situation",
                    text = "Suddenly, the path was blocked by a family of sleepy bears! These weren't scary bears—they were just grumpy because they couldn't find any bedtime snacks.\n\n\"I've got this!\" Theo shouted. He reached into Trike's sticker-pouch and handed the bears shiny apple stickers. When the bears licked them, they tasted just like real, crunchy apples! The bears danced so happily they tripped. \"Oh no! A scraped knee!\" Jess cried. She pulled a soft clean diaper from her pack to wrap as a bandage and secured it with her emergency golden sticker."
                ),
                StoryChapter(
                    heading = "Chapter 3: A Star Is Born",
                    text = "To thank the explorers, the bears asked for a lullaby. This was Bear Bear's moment. She stood up on a mossy stump, took a deep breath, and sang a warm, operatic melody that echoed gently through Dino-Valley. Even the grumpy lizards stopped teasing and listened in awe.\n\nAs the sun dipped below the clay hills, the three explorers, Trike, Bear Bear, and the sleepy bears shared a big basket of crisp red apples and drifted off to sleep under the stars."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "warm bedtime intro", "Welcome to Dino-Valley, where Theo, Jess, and Norah are setting out on the Great Sticker Expedition!", "Family Narrator"),
                ScriptLine("THEO & TRIKE", "patting Trike's sticker-covered horn", "Stickers ready, Trike! Nobody in Dino-Valley stays grumpy when we share apple stickers!", "Theo (4)", "[STOMP!]"),
                ScriptLine("NORAH & BEAR BEAR", "whispering gently to Bear Bear", "Don't listen to those silly lizards, Bear Bear. You have a voice that can shake the stars!", "Norah (7)"),
                ScriptLine("JESS THE SCOUT", "opening the magical backpack", "Oh no, a scraped bear knee! Good thing I packed a soft bandage and my emergency golden sticker!", "Jess (5)", "[ZAP!]"),
                ScriptLine("NORAH & BEAR BEAR", "singing a soft, starry lullaby", "La-la-laaa... sleep tight, Dino-Valley!", "Norah (7)"),
                ScriptLine("ALL TOGETHER", "yawning together, hugging pillows", "Goodnight, Trike! Goodnight, Dino-Valley! Sweet dreams!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-picnic-woods",
            title = "The Picnic in the Whispering Woods",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Norah (7)", "Jesse (5)", "Theo (4)", "Uncle Paul"),
            themes = listOf("Whispering Woods", "Hattie the Hedgehog", "Puddles the Ducky", "Whiskers the Flying Kitten", "Snack Sharing"),
            moral = "Sharing snacks makes the picnic sweet and keeps all friends smiling.",
            characters = listOf(
                StoryCharacter("Hattie the Hedgehog", "Soft prickles and wiggly nose with crunchy veggie straws", "Norah (7)", "🦔", "Gentle, sniffing and munching"),
                StoryCharacter("Puddles the Ducky", "Yellow ducky in a tiny rain hat with squishy gummy bears", "Jesse (5)", "🦆", "Cheery quacks and waddling"),
                StoryCharacter("Whiskers the Flying Kitten", "Sparkly winged kitten rolling a giant red apple", "Norah (7)", "🐱", "Fluttering wings and gentle purrs"),
                StoryCharacter("Theo the Snack Master", "Loves crunchy apples and salty veggie straws", "Theo (4)", "🍎", "Chunky crunch sounds!"),
                StoryCharacter("Narrator", "Woodland storyteller", "Family Narrator", "📖", "Cozy forest calm")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: A Blanket in the Whispering Woods",
                    text = "Deep in the Whispering Woods, Hattie the Hedgehog arrived with a bag of crunchy veggie straws, Puddles the Ducky waddled up in his tiny rain hat carrying squishy gummy bears, and Whiskers the Flying Kitten fluttered in rolling a giant red apple.\n\nAt first, everyone held tightly to their own favorite treat. Then Papa Bear strolled into the clearing with a big wooden picnic bowl."
                ),
                StoryChapter(
                    heading = "Chapter 2: The Friendship Salad",
                    text = "Papa Bear gently sliced the giant red apple into crisp pieces, poured the veggie straws into the center bowl, and sprinkled the squishy gummy bears on top. \"Now,\" said Papa Bear, \"it's a Friendship Salad!\"\n\nPuddles crunched an apple slice, Whiskers nibbled a salty veggie straw, Hattie popped a sweet gummy bear, and Theo cheered for the crunchiest picnic ever. Sharing made every bite twice as delicious. As twilight settled over the moss, everyone curled up under soft leaves and drifted fast asleep."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "cozy forest calm", "Deep in the Whispering Woods, the friends unpacked their favorite snacks on a checkered blanket.", "Family Narrator"),
                ScriptLine("HATTIE THE HEDGEHOG", "wiggling nose, holding veggie straws", "Sniff-sniff! My crunchy veggie straws are ready for the picnic!", "Norah (7)"),
                ScriptLine("PUDDLES THE DUCKY", "adjusting tiny rain hat", "Quack! Look at my squishy gummy bears!", "Jesse (5)", "[QUACK!]"),
                ScriptLine("WHISKERS THE FLYING KITTEN", "fluttering sparkly wings", "Purr! And I rolled a giant crisp red apple all the way here!", "Norah (7)"),
                ScriptLine("THEO THE SNACK MASTER", "tasting the Friendship Salad", "Crunch, munch! Sharing our snacks makes the best Friendship Salad ever!", "Theo (4)", "[CRUNCH!]"),
                ScriptLine("ALL TOGETHER", "curling up under mossy blankets", "Goodnight, Whispering Woods! Sweet dreams!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-daddy-hug",
            title = "The Bumps, The Pokes, and The Daddy Hug",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Norah (7)", "Jesse (5)", "Theo (4)", "Leo", "Uncle Paul"),
            themes = listOf("Winter Garden", "Chippy Chickadee", "Sticky Burrs", "Daddy Hug"),
            moral = "No matter how bumpy or pokey the day gets, a Daddy Hug cures everything.",
            characters = listOf(
                StoryCharacter("Chippy the Chickadee", "Tiny tired bird who takes a tumble into the stickers", "Norah (7)", "🐦", "Soft chirps and flutter"),
                StoryCharacter("Barnaby Bear", "Big friendly bear carrying comforting words", "Jesse (5)", "🐻", "Warm rumble"),
                StoryCharacter("Theo the Helper", "Bringing cozy blankets and soft pats", "Theo (4)", "🧸", "Cheering hugs!"),
                StoryCharacter("Daddy", "Warm, open arms for the biggest bedtime hug", "Uncle Paul", "🫂", "Loving, protective dad voice"),
                StoryCharacter("Narrator", "Bedtime hearth guide", "Family Narrator", "📖", "Peaceful and reassuring")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: The Pokey Winter Garden",
                    text = "In the quiet Winter Garden, little Chippy the Chickadee had a very bumpy afternoon. First he tripped over a frosty twig—bonk!—and then he landed right in a patch of sticky burrs—ouch! His feathers were ruffled and he felt like crying."
                ),
                StoryChapter(
                    heading = "Chapter 2: Helpers and the Big Daddy Hug",
                    text = "Barnaby Bear rumbled over with kind words, and Theo the Helper gently brushed away the sticky burrs and tucked a soft blanket around Chippy's wings.\n\nThen Daddy opened his warm arms wide for the biggest, coziest Daddy Hug in the world. Instantly, every bump and poke faded away. Safe, warm, and loved, Chippy and all his friends yawned and drifted into peaceful sleep."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "peaceful hearth voice", "It had been a bumpy, pokey afternoon in the Winter Garden.", "Family Narrator"),
                ScriptLine("CHIPPY THE CHICKADEE", "ruffled feathers, soft chirp", "Cheep... I tumbled into the sticky burrs and bumped my wing!", "Norah (7)"),
                ScriptLine("BARNABY BEAR", "warm gentle rumble", "Don't worry, little buddy. Even big bears have bumpy days.", "Jesse (5)"),
                ScriptLine("THEO THE HELPER", "bringing a cozy blanket", "Here's a soft blanket and gentle pats to make it all better!", "Theo (4)"),
                ScriptLine("DADDY", "opening arms wide for a bear hug", "Come here, everyone—time for the biggest, warmest Daddy Hug!", "Uncle Paul", "[HUG!]"),
                ScriptLine("ALL TOGETHER", "snuggling in warm and safe", "Goodnight, Winter Garden! Sweet dreams!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-hops-apples",
            videoFileName = "02_hops_and_the_apple_surprise.mp4",
            title = "Hops and the Apple Surprise",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Theo (4)", "Uncle Paul"),
            themes = listOf("Oak Tree Burrow", "Hops the Bunny", "Birthday Cupcakes", "Tissue Paper Mountain", "Millions of Apples"),
            moral = "Love connects family across any distance, wrapped in sweet cozy surprises.",
            characters = listOf(
                StoryCharacter("Hops the Bunny", "Sweet birthday bunny who loves veggie straws & cupcakes", "Theo (4)", "🐰", "Cozy twitchy nose and soft hops"),
                StoryCharacter("Applesauce Dip", "Sweet and salty snack dip", "Theo (4)", "🍎", "Crunch-crunch dip!"),
                StoryCharacter("Narrator", "Sleepy burrow narrator", "Family Narrator", "📖", "Slow, sleepy, melodic bedtime pacing")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: The Cozy Oak Tree Burrow",
                    text = "Inside the warm Oak Tree Burrow, Hops the Bunny twitched his little nose. Tomorrow was a big celebration, and the burrow was piled high with crinkly Tissue Paper Mountains and shiny birthday cupcakes.\n\nOutside the window, the night breeze whispered through the leaves, and Hops wondered what sweet surprise might be waiting."
                ),
                StoryChapter(
                    heading = "Chapter 2: Millions of Apples",
                    text = "Tip-tap! Right by the burrow door sat a glowing basket overflowing with crisp red apples, veggie straws, and a bowl of warm Applesauce Dip—a gift sent with love from family far and near.\n\nHops took one happy crunch, smiled a big sleepy bunny smile, and burrowed deep into the soft tissue-paper pillows for sweet dreams."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "slow, sleepy burrow voice", "Inside the cozy Oak Tree Burrow, Hops the Bunny wiggled his nose at the Tissue Paper Mountain.", "Family Narrator"),
                ScriptLine("HOPS THE BUNNY", "twitching nose, hopping softly", "Hop, hop! Look at all these birthday cupcakes and crinkly pillows—and wait, what's at the door?", "Theo (4)", "[HOP!]"),
                ScriptLine("APPLESAUCE DIP", "cheerful snack voice", "Surprise! Millions of crisp apples and warm Applesauce Dip, wrapped with family love!", "Theo (4)", "[CRUNCH!]"),
                ScriptLine("ALL TOGETHER", "burrowing into cozy pillows, yawning", "Goodnight, Hops! Sweet dreams in the Oak Tree Burrow!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-dinokart-blanket",
            title = "The Great Dino-Kart Blanket Race",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Theo (4)", "Jesse (5)", "Norah (7)", "Uncle Paul"),
            themes = listOf("Playroom Speedway", "Blanket Highway", "Tissue Paper Mountains", "Lego Race Karts", "Mario Kart Theme"),
            moral = "Speed is fun, but racing together and snuggling into blankets wins first place.",
            characters = listOf(
                StoryCharacter("T-Rex Kart Champion", "Lego engine roaring with colorful stud exhaust", "Theo (4)", "🦖", "Vroooom! Banana peel dodge!"),
                StoryCharacter("Speedy Raptor", "Chewy necklace steering wheel and tissue paper turbo", "Jesse (5)", "🏎️", "Drifting around blanket corners!"),
                StoryCharacter("Princess Kittycorn", "Sparkly tissue paper glide kart", "Norah (7)", "🦄", "Giggling turbo boost!"),
                StoryCharacter("Lakitu / Narrator", "Race flag announcer and bedtime checker", "Family Narrator", "🏁", "Excited announcer calming to sleepy finish")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: On Your Marks on Blanket Highway",
                    text = "The race was about to start! The dinosaurs lined up on the fuzzy blanket road. Pip rolled her Lego racer to the starting line next to the T-Rex. \"Welcome to Dino-Kart!\" roared a Triceratops announcer. \"On your marks... Get set... GO!\""
                ),
                StoryChapter(
                    heading = "Chapter 2: Star Power & the Nap Fort Finish",
                    text = "VROOM! The karts zoomed down the blanket track. The T-Rex tossed a pretend banana peel behind him—slip!—and a Stegosaurus spun into a pile of tissue paper. Pip tapped her dashboard for STAR POWER! Her Lego kart glowed, its tiny gears whirred, and she zipped across the finish line first!\n\nAfter the big race, all the dinosaurs and kittycorns gathered the racetrack blankets and tissue paper mountains to build the softest, crinkliest nap fort in the world."
                )
            ),
            scriptLines = listOf(
                ScriptLine("LAKITU / NARRATOR", "excited race announcer", "Welcome to Playroom Speedway! Drivers, start your Lego engines!", "Family Narrator"),
                ScriptLine("T-REX KART CHAMPION", "roaring down Blanket Highway", "VROOOOM! Watch out for my pretend banana peel!", "Theo (4)", "[VROOM!]"),
                ScriptLine("SPEEDY RAPTOR", "drifting around Tissue Paper Mountain", "Skrrrrt! Drifting around the blanket corner at turbo speed!", "Jesse (5)"),
                ScriptLine("PRINCESS KITTYCORN", "hitting the Star Power boost", "STAR POWER! Zipping over Rainbow Road to the finish line!", "Norah (7)", "[ZOOM!]"),
                ScriptLine("ALL TOGETHER", "piling blankets into a cozy nap fort", "First place for snuggling! Goodnight, Dino-Kart racers!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-kindness-moon",
            title = "The Kindness Moon",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Norah (7)", "Jesse (5)", "Theo (4)", "Uncle Paul"),
            themes = listOf("Cozy Moon", "Dirty Blonde Trio", "Rosie the Kittycorn", "Puppy Friend", "Sweet Bananas"),
            moral = "Kindness shines brighter than the stars and lights the way home.",
            characters = listOf(
                StoryCharacter("Norah", "Brave leader with messy dirty-blonde hair", "Norah (7)", "👧", "Sparkling ideas!"),
                StoryCharacter("Jesse", "Adventurous explorer sharing dog treats", "Jesse (5)", "👦", "High energy and big laughs!"),
                StoryCharacter("Theo", "Banana-loving moon scout", "Theo (4)", "🍌", "Banana power!"),
                StoryCharacter("Rosie the Kittycorn", "Gentle horn glowing with kindness", "Norah (7)", "🦄", "Soft sparkly purr"),
                StoryCharacter("Narrator", "Starlight dreamer", "Family Narrator", "📖", "Soft twilight tone")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: Snacks on the Kindness Moon",
                    text = "Up on the Cozy Moon, some grumpy kitties teased Rosie the Kittycorn for being friends with a little puppy. Norah whispered to Rosie, \"Your heart is kind, Rosie. Friendship is special.\" Theo opened his magic backpack and pulled out big red apples, juicy oranges, and long yellow bananas for everyone to share—even the puppy!"
                ),
                StoryChapter(
                    heading = "Chapter 2: Koma's Brave Rescue",
                    text = "Just then, a mischievous owl swooped down! Jesse called out, \"Koma! Save her!\" and a huge, brave dog named Koma bounded across the moon, gently catching Rosie safe and sound. The grumpy kitties apologized, and everyone curled into a big warm cuddle as Grandma Leo's gentle starlight whispered, \"Remember, my sweet children, that kindness counts.\""
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "soft twilight tone", "High above the clouds, Norah, Jesse, and Theo stood on the glowing Kindness Moon.", "Family Narrator"),
                ScriptLine("NORAH", "comforting Rosie gently", "Your heart is kind, Rosie. Friendship is always special.", "Norah (7)"),
                ScriptLine("THEO", "handing out bananas from his backpack", "Banana power! Sweet bananas and apples for everyone—even the puppy!", "Theo (4)", "[CHEER!]"),
                ScriptLine("JESSE", "calling out bravely", "Koma! Save Rosie from that mischievous owl!", "Jesse (5)"),
                ScriptLine("ROSIE THE KITTYCORN", "purring softly in a group cuddle", "Thank you, friends! Kindness shines brighter than all the stars.", "Norah (7)"),
                ScriptLine("ALL TOGETHER", "drifting off under Grandma Leo's starlight", "Kindness counts... goodnight, Kindness Moon!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-minnie-forest",
            title = "Minnie's Groovy Forest Playdate",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Leo", "Theo (4)", "Jesse (5)", "Norah (7)", "Ellie (1)", "Uncle Paul"),
            themes = listOf("Sleepy Star", "Grandma Leo Book", "Minnie the Big Dog", "Living Apple", "Baby Sister Ellie"),
            moral = "In the groovy forest, big dogs and tiny kittens are the dearest of friends.",
            characters = listOf(
                StoryCharacter("Grandma Leo", "Reading the glowing yellow bedtime book", "Leo", "👵", "Gentle, loving grandma voice"),
                StoryCharacter("Minnie the Big Dog", "Gentle giant dog trotting through groovy trees", "Jesse (5)", "🐕", "Deep happy woof and tail wags"),
                StoryCharacter("Teeny Kitten", "Smallest kitten discovering forest secrets", "Norah (7)", "🐱", "High squeaky meows"),
                StoryCharacter("The Living Apple", "Talking crisp red apple sharing giggles", "Theo (4)", "🍎", "Bouncing crunchy jokes!"),
                StoryCharacter("Baby Ellie", "Giggling with her shiny rattle", "Ellie (1)", "🍼", "Sweet baby babble: ba-ba!"),
                StoryCharacter("Narrator", "Sleepy star keeper", "Family Narrator", "📖", "Tranquil bedtime warmth")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: The Groovy Forest Parade",
                    text = "In the groovy forest, a teeny-tiny fluffy kitten listened to a wise old owl teach about friendship. Suddenly a rat in a tiny helmet zipped past on a micro-motorcycle—beep beep!—while an acrobat rat juggled acorns on a rope swing. High above the treetops, Baby Ellie floated gently with a giant red balloon tied to her diaper, waving happily!"
                ),
                StoryChapter(
                    heading = "Chapter 2: The Twig Piano & Sleepy Star",
                    text = "On the forest floor, a friendly Living Apple with stick arms and legs walked along looking for someone to share a snack, while a fluffy kitten played a merry tune on a twig grand piano. Watching over them all was Goose—part plump chicken, part elephant—who let out a happy \"SQQUEEEEEEEAK!\"\n\nGrandma Leo closed her glowing yellow bedtime book, and Minnie the Big Dog curled up with the teeny kitten as everyone drifted into a groovy forest dream."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "tranquil bedtime warmth", "Under the Sleepy Star, Grandma Leo opened her glowing yellow bedtime book.", "Family Narrator"),
                ScriptLine("GRANDMA LEO", "gentle, loving grandma voice", "Once upon a time in the groovy forest, big dogs and tiny kittens played together...", "Leo"),
                ScriptLine("MINNIE THE BIG DOG", "happy tail wags and gentle woof", "Woof-woof! Look at that rat on the micro-motorcycle—beep beep!", "Jesse (5)", "[WOOF!]"),
                ScriptLine("TEENY KITTEN", "playing a twig grand piano", "Meow-meow! Listen to my bedtime piano song!", "Norah (7)"),
                ScriptLine("THE LIVING APPLE", "bouncing cheerfully", "Who wants a crunchy, giggly forest snack?", "Theo (4)"),
                ScriptLine("BABY ELLIE", "waving from her red balloon", "Ba-ba! Giggle!", "Ellie (1)"),
                ScriptLine("ALL TOGETHER", "snuggling down under the Sleepy Star", "Goodnight, groovy forest! Sweet dreams!", "All Cast", "[YAWN!]")
            )
        ),
        Story(
            id = "gemini-stinky-lake",
            title = "The Stinky Lake Launch",
            createdDate = "Nov 15, 2026",
            contributors = listOf("Norah (7)", "Jessie (5)", "Theo (4)", "Sam", "Uncle Pepper"),
            themes = listOf("Summer Lake Dock", "Soft Bunny", "Stinky Little Puppy", "Crisp Apple", "Space Ansible Radios"),
            moral = "Even stinky dock adventures end with laughter, cool breezes, and good dreams.",
            characters = listOf(
                StoryCharacter("Dock Bunny", "Soft lake grass nibbler", "Norah (7)", "🐰", "Quiet nose wiggles"),
                StoryCharacter("Stinky the Puppy", "Proudly rolled in lakeside mud", "Jessie (5)", "🐶", "Silly stinky yips! [SNORT!]"),
                StoryCharacter("Theo the Navigator", "Holding the crisp golden apple", "Theo (4)", "🍏", "Crunching and pointing the way!"),
                StoryCharacter("Uncle Pepper & Sam", "Tuning the dock space radio ansible", "Uncle Pepper", "📻", "Beep-boop lake dispatch"),
                StoryCharacter("Narrator", "Sunset lakeside keeper", "Family Narrator", "📖", "Warm summer dusk")
            ),
            chapters = listOf(
                StoryChapter(
                    heading = "Chapter 1: Muddy Paws on the Lake Dock",
                    text = "At sunset on the Summer Lake Dock, Dock Bunny nibbled soft lakeside grass while Uncle Pepper and Sam tuned the blinking space-ansible radio. Suddenly—SPLASH!—Stinky the Puppy trotted onto the wooden dock covered head-to-tail in squishy lake mud!"
                ),
                StoryChapter(
                    heading = "Chapter 2: Space Radio Lullaby",
                    text = "\"Phew! Stinky puppy!\" laughed Theo the Navigator, holding up a crisp golden apple. One quick rinse in the warm lake water and a fluffy towel later, Stinky smelled like fresh pine needles again. With the space radio humming a soft beep-boop lullaby, everyone watched the fireflies and drifted off to sleep."
                )
            ),
            scriptLines = listOf(
                ScriptLine("NARRATOR", "warm summer dusk", "The sun dipped low over the Summer Lake Dock as the fireflies began to glow.", "Family Narrator"),
                ScriptLine("UNCLE PEPPER & SAM", "tuning the space-ansible radio", "Beep-boop! Lake Dock Launch Control is online and ready for bedtime!", "Uncle Pepper", "[BEEP!]"),
                ScriptLine("STINKY THE PUPPY", "shaking off lake mud proudly", "Arf-snort! I found the squishiest mud puddle by the dock!", "Jessie (5)", "[SNORT!]"),
                ScriptLine("DOCK BUNNY", "wiggling nose, handing over a towel", "Oh my! Time for a splash rinse and a cozy towel wrap!", "Norah (7)"),
                ScriptLine("THEO THE NAVIGATOR", "crunching a crisp golden apple", "Crunch! All clean and ready for firefly watching!", "Theo (4)", "[CRUNCH!]"),
                ScriptLine("ALL TOGETHER", "listening to the soft lake breeze", "Goodnight, Summer Lake Dock! Sweet dreams!", "All Cast", "[YAWN!]")
            )
        )
    )
}
