package com.pancoast.storystudio.ui

import android.content.Context
import android.os.Build
import android.os.Environment
import android.os.VibrationEffect
import android.os.Vibrator
import android.speech.tts.TextToSpeech
import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.pancoast.storystudio.data.StoryRepository
import com.pancoast.storystudio.model.ScriptLine
import com.pancoast.storystudio.model.Story
import java.io.File
import java.util.Locale

fun findStoryVideoFile(context: Context, story: Story): File? {
    val candidates = listOfNotNull(
        story.videoFileName,
        when (story.id) {
            "kitty-maid-forgiven-dino" -> "03_the_kitty_maid_and_the_forgiven_dinosaur_claymation.mp4"
            "gemini-dino-stickers" -> "01_dino_valley_sticker_expedition.mp4"
            "gemini-hops-apples" -> "02_hops_and_the_apple_surprise.mp4"
            else -> null
        }
    )

    val appMoviesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES)
    if (appMoviesDir != null && appMoviesDir.exists()) {
        for (name in candidates) {
            val file = File(appMoviesDir, name)
            if (file.exists() && file.length() > 0) return file
        }
        appMoviesDir.listFiles()?.forEach { file ->
            for (name in candidates) {
                if (file.name.equals(name, ignoreCase = true) && file.length() > 0) return file
            }
        }
    }

    val publicDir = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "StoryStudio")
    if (publicDir.exists()) {
        for (name in candidates) {
            val file = File(publicDir, name)
            if (file.exists() && file.length() > 0) return file
        }
    }

    val fallbackDir = File("/sdcard/Movies/StoryStudio")
    if (fallbackDir.exists()) {
        for (name in candidates) {
            val file = File(fallbackDir, name)
            if (file.exists() && file.length() > 0) return file
        }
    }

    return null
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryStudioAppRoot() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Vault) }
    var activeStory by remember { mutableStateOf<Story?>(StoryRepository.getAllStories().firstOrNull()) }

    val context = LocalContext.current
    var tts: TextToSpeech? by remember { mutableStateOf(null) }
    var isTtsReady by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        var speech: TextToSpeech? = null
        speech = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                speech?.language = Locale.US
                speech?.setPitch(1.2f)
                speech?.setSpeechRate(0.9f)
                isTtsReady = true
            }
        }
        tts = speech
        onDispose {
            speech.stop()
            speech.shutdown()
        }
    }

    fun speak(text: String) {
        if (isTtsReady) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "story_tts_${System.currentTimeMillis()}")
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .safeDrawingPadding(),
        color = Color(0xFF0F172A)
    ) {
        when (val s = currentScreen) {
            Screen.Vault -> {
                StoryVaultScreen(
                    onSelectStory = { story ->
                        activeStory = story
                        currentScreen = Screen.Viewer
                    },
                    onCreateNew = {
                        currentScreen = Screen.Builder
                    }
                )
            }
            Screen.Builder -> {
                StoryBuilderScreen(
                    onStoryCreated = { newStory ->
                        activeStory = newStory
                        currentScreen = Screen.Viewer
                    },
                    onBack = {
                        currentScreen = Screen.Vault
                    }
                )
            }
            Screen.Viewer -> {
                activeStory?.let { story ->
                    StoryViewerScreen(
                        story = story,
                        onBack = {
                            tts?.stop()
                            currentScreen = Screen.Vault
                        },
                        onSpeak = { text -> speak(text) },
                        onStopSpeak = { tts?.stop() }
                    )
                } ?: run {
                    currentScreen = Screen.Vault
                }
            }
        }
    }
}

sealed class Screen {
    object Vault : Screen()
    object Builder : Screen()
    object Viewer : Screen()
}

@Composable
fun StoryVaultScreen(
    onSelectStory: (Story) -> Unit,
    onCreateNew: () -> Unit
) {
    var stories by remember { mutableStateOf(StoryRepository.getAllStories()) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pastedText by remember { mutableStateOf("") }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false },
            title = {
                Text("📥 Paste Story from Gemini", color = Color(0xFFFFD54F), fontWeight = FontWeight.Bold)
            },
            text = {
                Column {
                    Text(
                        "Copy your story text or table-read script from the Gemini app and paste it below:",
                        color = Color(0xFFCBD5E1),
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = pastedText,
                        onValueChange = { pastedText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        placeholder = { Text("Paste story text here...", color = Color(0xFF64748B)) }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (pastedText.isNotBlank()) {
                            val imported = com.pancoast.storystudio.data.StoryParser.parseRawGeminiText(pastedText)
                            stories = StoryRepository.getAllStories()
                            showPasteDialog = false
                            pastedText = ""
                            onSelectStory(imported)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981))
                ) {
                    Text("Import & Read", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showPasteDialog = false }) {
                    Text("Cancel", color = Color(0xFF94A3B8))
                }
            },
            containerColor = Color(0xFF1E293B)
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "🏺 Story Studio",
                        color = Color(0xFFFFD54F),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "Claymation Bedtime Vault & Scripts",
                        color = Color(0xFF94A3B8),
                        fontSize = 14.sp
                    )
                }

                Surface(
                    color = Color(0xFF1E293B),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF38BDF8))
                ) {
                    Text(
                        text = "${stories.size} Stories",
                        color = Color(0xFF38BDF8),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            // Quick Import Button Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { showPasteDialog = true },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF38BDF8))
                ) {
                    Text("📥 Paste from Gemini App", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Stories List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(stories) { story ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(6.dp, RoundedCornerShape(20.dp))
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onSelectStory(story) },
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = story.createdDate,
                                    color = Color(0xFF38BDF8),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (story.videoFileName != null) {
                                        Surface(
                                            color = Color(0xFF78350F),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = "🎬 Movie",
                                                color = Color(0xFFFDE68A),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = "🎭 Table-Read Ready",
                                        color = Color(0xFF10B981),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = story.title,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Contributors
                            Text(
                                text = "Contributors: " + story.contributors.joinToString(", "),
                                color = Color(0xFFFFD54F),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "💡 Moral: " + story.moral,
                                color = Color(0xFFCBD5E1),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }

        // Floating Action Button to Build New Story
        ExtendedFloatingActionButton(
            onClick = onCreateNew,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp),
            containerColor = Color(0xFFF59E0B),
            contentColor = Color.Black
        ) {
            Text(text = "✨ Pitch New Story", fontWeight = FontWeight.Black, fontSize = 16.sp)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StoryBuilderScreen(
    onStoryCreated: (Story) -> Unit,
    onBack: () -> Unit
) {
    val kidsOptions = listOf("Norah (7)", "Jesse (5)", "Theo (4)", "Ellie (1)", "Uncle Paul")
    val selectedKids = remember { mutableStateListOf("Norah (7)", "Jesse (5)", "Theo (4)", "Ellie (1)", "Uncle Paul") }

    val settingsOptions = listOf(
        "Tabletop Zoo Vet Clinic" to "🏥",
        "Marshmallow Moon" to "🌕",
        "Pillow Mountain" to "🏔️",
        "Dinosaur Lagoon" to "🌴",
        "Enchanted Treehouse" to "🌳"
    )
    var selectedSetting by remember { mutableStateOf(settingsOptions.first()) }

    val heroesOptions = listOf(
        Triple("Mittens the Kitty Maid", "🐱", "Prim, polite with feather duster"),
        Triple("Barnaby the Baby Dog", "🐶", "Bouncy puppy who yips 'Hi!'"),
        Triple("Rexy the Dinosaur", "🦖", "Terrifying roar, then gentle giant"),
        Triple("Captain Barnaby", "🦕", "Brave triceratops with colander helmet"),
        Triple("Gigi the Baby Giraffe", "🦒", "Reaching high: 'Up! Up! Up!'")
    )
    var selectedHero by remember { mutableStateOf(heroesOptions.first()) }

    val obstaclesOptions = listOf(
        "Pokey pinecone stuck in toe" to "🌲",
        "Squished bananas & apples on the slide" to "🍌",
        "Peanut butter rocket thruster hiccup" to "🚀",
        "Giant twisty slide too tall to climb" to "🛝"
    )
    var selectedObstacle by remember { mutableStateOf(obstaclesOptions.first()) }

    val moralsOptions = listOf(
        "Forgiveness turns scary mistakes into friendships" to "❤️",
        "Teamwork makes big adventures cozy" to "🤝",
        "Sharing snacks makes everyone smile" to "🍎",
        "Being brave means asking for help" to "⭐"
    )
    var selectedMoral by remember { mutableStateOf(moralsOptions.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = onBack, shape = RoundedCornerShape(12.dp)) {
                Text("← Back", color = Color.White)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "🎨 Kid Story Builder",
                color = Color(0xFFFFD54F),
                fontSize = 22.sp,
                fontWeight = FontWeight.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 1. Who is Pitching?
        Text("1. Story Creators Tonight", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            kidsOptions.forEach { kid ->
                val isSelected = selectedKids.contains(kid)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) selectedKids.remove(kid) else selectedKids.add(kid)
                    },
                    label = { Text(kid, fontSize = 12.sp) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. Setting
        Text("2. Magical Tabletop Setting", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        settingsOptions.forEach { pair ->
            val isSelected = selectedSetting == pair
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { selectedSetting = pair },
                colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFF2563EB) else Color(0xFF1E293B))
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(pair.second, fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(pair.first, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Main Hero
        Text("3. Clay Hero", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        heroesOptions.forEach { triple ->
            val isSelected = selectedHero == triple
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { selectedHero = triple },
                colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFF10B981) else Color(0xFF1E293B))
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(triple.second, fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(triple.first, color = Color.White, fontWeight = FontWeight.Bold)
                        Text(triple.third, color = Color(0xFFCBD5E1), fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 4. Silly Obstacle
        Text("4. Silly Obstacle", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        obstaclesOptions.forEach { pair ->
            val isSelected = selectedObstacle == pair
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { selectedObstacle = pair },
                colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFFF59E0B) else Color(0xFF1E293B))
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(pair.second, fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(pair.first, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 5. Moral / Heart
        Text("5. Bedtime Heart / Moral", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        moralsOptions.forEach { pair ->
            val isSelected = selectedMoral == pair
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { selectedMoral = pair },
                colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFF8B5CF6) else Color(0xFF1E293B))
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(pair.second, fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(pair.first, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val newStory = StoryRepository.buildNewStory(
                    selectedKids = selectedKids.ifEmpty { listOf("Norah", "Jesse", "Theo", "Ellie", "Uncle Paul") },
                    setting = selectedSetting.first,
                    heroName = selectedHero.first,
                    heroEmoji = selectedHero.second,
                    obstacle = selectedObstacle.first,
                    moral = selectedMoral.first
                )
                onStoryCreated(newStory)
            },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
            shape = RoundedCornerShape(18.dp)
        ) {
            Text("🚀 Craft Bedtime Story & Script!", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Black)
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun StoryViewerScreen(
    story: Story,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeak: () -> Unit
) {
    var viewMode by remember { mutableStateOf(0) } // 0 = Storybook, 1 = Table-Read Script
    val context = LocalContext.current
    val vibrator = remember { context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator }

    fun buzz() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator?.vibrate(VibrationEffect.createOneShot(80, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            vibrator?.vibrate(80)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Navigation Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = onBack, shape = RoundedCornerShape(12.dp)) {
                Text("← Vault", color = Color.White)
            }

            // Mode Selector Pill
            Surface(
                color = Color(0xFF1E293B),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF475569))
            ) {
                Row(modifier = Modifier.padding(4.dp)) {
                    Surface(
                        color = if (viewMode == 0) Color(0xFF2563EB) else Color.Transparent,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.clickable {
                            onStopSpeak()
                            viewMode = 0
                        }
                    ) {
                        Text(
                            text = "📖 Story",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }

                    Surface(
                        color = if (viewMode == 1) Color(0xFF10B981) else Color.Transparent,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.clickable {
                            onStopSpeak()
                            viewMode = 1
                        }
                    ) {
                        Text(
                            text = "🎭 Script",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }

                    Surface(
                        color = if (viewMode == 2) Color(0xFFF59E0B) else Color.Transparent,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.clickable {
                            onStopSpeak()
                            viewMode = 2
                        }
                    ) {
                        Text(
                            text = "🎬 Movie",
                            color = if (viewMode == 2) Color.Black else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Title Header
        Text(
            text = story.title,
            color = Color(0xFFFFD54F),
            fontSize = 20.sp,
            fontWeight = FontWeight.Black
        )
        Text(
            text = "With " + story.contributors.joinToString(", "),
            color = Color(0xFF94A3B8),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (viewMode == 0) {
            // READ-ALOUD STORYBOOK
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 30.dp)
            ) {
                items(story.chapters) { chapter ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = chapter.heading,
                                    color = Color(0xFF38BDF8),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Button(
                                    onClick = { onSpeak(chapter.text) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155)),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("🔊 Read", fontSize = 12.sp, color = Color.White)
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = chapter.text,
                                color = Color(0xFFF1F5F9),
                                fontSize = 15.sp,
                                lineHeight = 22.sp
                            )
                        }
                    }
                }
            }
        } else if (viewMode == 1) {
            // PERFORMABLE FAMILY TABLE-READ SCRIPT
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 30.dp)
            ) {
                item {
                    // Cast of Characters Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF38BDF8)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🎭 Cast Roles & Voice Tips:",
                                color = Color(0xFF38BDF8),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            story.characters.forEach { char ->
                                Row(
                                    modifier = Modifier.padding(vertical = 2.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(char.emoji, fontSize = 16.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "${char.name} (${char.actor}): ",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        text = char.voiceTip,
                                        color = Color(0xFFCBD5E1),
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    }
                }

                items(story.scriptLines) { line ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        color = Color(0xFF2563EB),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = line.speaker,
                                            color = Color.White,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    if (line.actorBadge.isNotEmpty()) {
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Surface(
                                            color = Color(0xFF065F46),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = line.actorBadge,
                                                color = Color(0xFFA7F3D0),
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }

                                Row {
                                    line.soundEffect?.let { sfx ->
                                        Button(
                                            onClick = {
                                                buzz()
                                                onSpeak(sfx)
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Text(sfx, fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                                        }
                                        Spacer(modifier = Modifier.width(6.dp))
                                    }

                                    IconButton(
                                        onClick = { onSpeak(line.line) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Text("🔊", fontSize = 14.sp)
                                    }
                                }
                            }

                            if (line.cue.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "[${line.cue}]",
                                    color = Color(0xFF94A3B8),
                                    fontSize = 12.sp,
                                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "\"${line.line}\"",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        } else if (viewMode == 2) {
            ClaymationMovieViewer(story = story)
        }
    }
}

@Composable
fun ClaymationMovieViewer(story: Story) {
    val context = LocalContext.current
    val videoFile = remember(story) { findStoryVideoFile(context, story) }
    var videoViewRef by remember { mutableStateOf<VideoView?>(null) }
    var playbackError by remember { mutableStateOf<String?>(null) }

    DisposableEffect(videoFile) {
        onDispose {
            try {
                videoViewRef?.stopPlayback()
            } catch (_: Exception) {}
            videoViewRef = null
        }
    }

    if (videoFile != null && videoFile.exists() && playbackError == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 16:9 Video Player Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .border(2.dp, Brush.horizontalGradient(listOf(Color(0xFFFFD54F), Color(0xFFF59E0B))), RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.Black)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f),
                    contentAlignment = Alignment.Center
                ) {
                    AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { ctx ->
                            VideoView(ctx).apply {
                                videoViewRef = this
                                val mediaController = MediaController(ctx)
                                mediaController.setAnchorView(this)
                                setMediaController(mediaController)
                                setVideoPath(videoFile.absolutePath)
                                setOnErrorListener { _, what, extra ->
                                    playbackError = "Could not play ${videoFile.name} (code $what/$extra)."
                                    true
                                }
                                setOnPreparedListener { mp ->
                                    mp.isLooping = true
                                    start()
                                }
                            }
                        }
                    )
                }
            }

            // Badges row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color(0xFF065F46),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "✨ Claymation Animated Edition",
                        color = Color(0xFFA7F3D0),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }

                Surface(
                    color = Color(0xFF1E293B),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF475569))
                ) {
                    Text(
                        text = "${videoFile.length() / (1024 * 1024)} MB • Offline Ready",
                        color = Color(0xFF94A3B8),
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            // Bedtime Moral Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "💡 Bedtime Heart & Moral",
                        color = Color(0xFFFFD54F),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = story.moral,
                        color = Color.White,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "🎬 Tap the video above to play, pause, or scrub. Looping is enabled for cozy bedtime relaxation.",
                        color = Color(0xFF94A3B8),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    } else {
        // Empty state when video isn't generated yet
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
            shape = RoundedCornerShape(20.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF59E0B))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🎬", fontSize = 48.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Claymation Movie Ready to Animate",
                    color = Color(0xFFFFD54F),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "This story already has a full bedtime script and chapters! You can ask Uncle Paul or Antigravity to craft the tactile claymation diorama scenes and render the video for this story anytime.",
                    color = Color(0xFFCBD5E1),
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
