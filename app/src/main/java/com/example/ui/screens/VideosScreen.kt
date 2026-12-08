package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.core.net.toUri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SmartDisplay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.lesson.model.AppLanguage
import com.example.model.VideoRepository
import com.example.model.VideoTutorial
import com.example.ui.components.CopaBottomNavigationBar
import com.example.ui.components.CopaNavSection
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryText

private const val YOUTUBE_EMBED_ORIGIN = "https://com.aistudio.copalearn.mvqxzt"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideosScreen(
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    onNavigateSection: (CopaNavSection) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    var isSearchActive by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedVideo by remember { mutableStateOf<VideoTutorial?>(null) }

    val allVideos = remember { VideoRepository.videoList }
    val filteredVideos = remember(searchQuery, allVideos, currentLanguage) {
        if (searchQuery.isBlank()) {
            allVideos
        } else {
            allVideos.filter {
                it.title.get(currentLanguage).contains(searchQuery, ignoreCase = true) ||
                    it.chapterName.get(currentLanguage).contains(searchQuery, ignoreCase = true) ||
                    it.source.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("videos_screen_root"),
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayCircle,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "वीडियो (Videos)"
                                AppLanguage.GUJARATI -> "વીડિયો (Videos)"
                                AppLanguage.ENGLISH -> "Videos"
                            },
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("videos_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { isSearchActive = !isSearchActive },
                        modifier = Modifier.testTag("videos_search_toggle")
                    ) {
                        Icon(
                            imageVector = if (isSearchActive) Icons.Default.Close else Icons.Default.Search,
                            contentDescription = "Search Videos",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                modifier = Modifier.background(
                    Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue))
                )
            )
        },
        bottomBar = {
            CopaBottomNavigationBar(
                currentSection = CopaNavSection.VIDEOS,
                currentLanguage = currentLanguage,
                onSectionSelected = onNavigateSection
            )
        },
        containerColor = AppBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("videos_list_column"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Optional Search Bar
            if (isSearchActive) {
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = PrimaryText,
                            fontWeight = FontWeight.Medium
                        ),
                        placeholder = {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "वीडियो ट्यूटोरियल खोजें..."
                                    AppLanguage.GUJARATI -> "વિડીયો ટ્યુટોરીયલ શોધો..."
                                    AppLanguage.ENGLISH -> "Search video tutorials..."
                                },
                                color = SecondaryText
                            )
                        },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = null, tint = PrimaryBlue)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { searchQuery = "" },
                                    modifier = Modifier.testTag("videos_search_clear")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Clear search",
                                        tint = SecondaryText
                                    )
                                }
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = PrimaryText,
                            unfocusedTextColor = PrimaryText,
                            disabledTextColor = SecondaryText,
                            cursorColor = PrimaryBlue,
                            selectionColors = TextSelectionColors(
                                handleColor = PrimaryBlue,
                                backgroundColor = PrimaryBlue.copy(alpha = 0.25f)
                            ),
                            focusedPlaceholderColor = SecondaryText,
                            unfocusedPlaceholderColor = SecondaryText,
                            focusedLeadingIconColor = PrimaryBlue,
                            unfocusedLeadingIconColor = PrimaryBlue,
                            focusedTrailingIconColor = SecondaryText,
                            unfocusedTrailingIconColor = SecondaryText,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = PrimaryBlue,
                            unfocusedBorderColor = AppBorder
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 600.dp)
                            .testTag("videos_search_input")
                    )
                }
            }

            // Hero Banner: Watch • Learn • Practice
            item {
                VideosHeroBanner(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                )
            }

            // Video Cards List or Empty State
            if (filteredVideos.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        border = BorderStroke(1.dp, AppBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 600.dp)
                            .padding(vertical = 12.dp)
                            .testTag("videos_empty_state_card")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 40.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFEFF6FF)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayCircle,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(40.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(18.dp))

                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अभी कोई वीडियो उपलब्ध नहीं है"
                                    AppLanguage.GUJARATI -> "હજી કોઈ વીડિયો ઉપલબ્ધ નથી"
                                    AppLanguage.ENGLISH -> "No Videos Available Yet"
                                },
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryText,
                                    fontSize = 18.sp
                                )
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "जब वीडियो जोड़े जाएंगे तो वे यहां दिखाई देंगे।"
                                    AppLanguage.GUJARATI -> "જ્યારે વીડિયો ઉમેરવામાં આવશે ત્યારે તે અહીં દેખાશે."
                                    AppLanguage.ENGLISH -> "Videos will appear here when they are added."
                                },
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = SecondaryText,
                                    fontSize = 14.sp
                                ),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(
                    items = filteredVideos,
                    key = { it.deduplicationKey }
                ) { video ->
                    VideoCardItem(
                        video = video,
                        language = currentLanguage,
                        onClick = { selectedVideo = video },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 600.dp)
                    )
                }
            }
        }
    }

    // In-App YouTube Video Player Modal (with automatic/manual YouTube app or browser fallback)
    selectedVideo?.let { video ->
        VideoPlayerDialog(
            video = video,
            language = currentLanguage,
            onDismiss = { selectedVideo = null }
        )
    }
}

@Composable
private fun VideosHeroBanner(
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F3987)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = modifier
            .height(140.dp)
            .testTag("videos_hero_banner")
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF0756D9), Color(0xFF1E3A8A), Color(0xFF0F172A))
                    )
                )
                .padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Watch • Learn • Practice",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black,
                            fontSize = 18.sp,
                            color = Color.White
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Educational Videos\nfor COPA Students",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                            color = Color(0xFFBAE6FD)
                        )
                    )
                }

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VideoCardItem(
    video: VideoTutorial,
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val thumbnailUrl = video.resolvedThumbnailUrl

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        border = BorderStroke(1.dp, AppBorder),
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("video_card_${video.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Responsive 16:9 YouTube Thumbnail Header with Clear Play Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .background(
                        Brush.linearGradient(
                            listOf(video.accentColor, DarkBlue)
                        )
                    )
                    .testTag("video_thumbnail_${video.id}"),
                contentAlignment = Alignment.Center
            ) {
                if (thumbnailUrl != null) {
                    SubcomposeAsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(thumbnailUrl)
                            .crossfade(true)
                            .build(),
                        contentDescription = video.title.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                        loading = {
                            VideoThumbnailFallbackBackdrop(video.accentColor)
                        },
                        error = {
                            VideoThumbnailFallbackBackdrop(video.accentColor)
                        }
                    )
                } else {
                    VideoThumbnailFallbackBackdrop(video.accentColor)
                }

                // Subtle gradient scrim for crisp contrast on Play button and badges
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.22f),
                                    Color.Black.copy(alpha = 0.14f),
                                    Color.Black.copy(alpha = 0.42f)
                                )
                            )
                        )
                )

                // Source Badge (YouTube) - Top Left
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = Color(0xD90F172A),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .testTag("video_source_badge_${video.id}")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SmartDisplay,
                            contentDescription = null,
                            tint = Color(0xFFFF3B30),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = video.source,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                // Clear Center Play Button
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .shadow(10.dp, CircleShape)
                        .clip(CircleShape)
                        .background(PrimaryBlue)
                        .border(2.5.dp, Color.White, CircleShape)
                        .testTag("video_play_button_${video.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Play ${video.title.get(language)}",
                        tint = Color.White,
                        modifier = Modifier.size(38.dp)
                    )
                }

                // Optional Duration Badge (only if real duration exists)
                if (video.duration.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color.Black.copy(alpha = 0.78f),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = video.duration,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            // Clean White Card Details Area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = video.title.get(language),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.testTag("video_title_${video.id}")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xFFEFF6FF),
                        border = BorderStroke(1.dp, AppBorder)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayCircle,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = video.source,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = PrimaryBlue,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp
                                )
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "वीडियो देखें"
                                AppLanguage.GUJARATI -> "વિડિઓ જુઓ"
                                AppLanguage.ENGLISH -> "Watch Video"
                            },
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = PrimaryBlue,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VideoThumbnailFallbackBackdrop(accentColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(accentColor, DarkBlue)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Computer,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.22f),
            modifier = Modifier.size(72.dp)
        )
    }
}

@Composable
private fun VideoPlayerDialog(
    video: VideoTutorial,
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val youtubeVideoId = video.youtubeVideoId
    var embedUnavailable by remember(video.id) { mutableStateOf(youtubeVideoId == null) }
    var isPlayerLoading by remember(video.id) { mutableStateOf(youtubeVideoId != null) }
    var autoFallbackTriggered by remember(video.id) { mutableStateOf(false) }

    // If in-app playback fails or is unsupported, automatically open in YouTube app or browser once
    LaunchedEffect(embedUnavailable) {
        if (embedUnavailable && !autoFallbackTriggered) {
            autoFallbackTriggered = true
            openYouTubeExternally(context, video)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .widthIn(max = 640.dp)
                .wrapContentHeight()
                .shadow(14.dp, RoundedCornerShape(24.dp))
                .testTag("video_player_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Blue Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                        .padding(start = 18.dp, end = 8.dp, top = 10.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = video.title.get(language),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            ),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.testTag("video_player_title")
                        )
                        Text(
                            text = video.source,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFFDBEAFE),
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("video_player_close_icon")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close video player",
                            tint = Color.White
                        )
                    }
                }

                // 16:9 Embedded YouTube Player Container or External Fallback Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .background(Color.Black)
                        .testTag("video_player_container"),
                    contentAlignment = Alignment.Center
                ) {
                    if (youtubeVideoId != null && !embedUnavailable) {
                        YouTubeEmbeddedWebView(
                            videoId = youtubeVideoId,
                            onPlayerReady = { isPlayerLoading = false },
                            onPlaybackUnavailable = {
                                isPlayerLoading = false
                                embedUnavailable = true
                            },
                            onOpenExternal = { openYouTubeExternally(context, video) },
                            modifier = Modifier.fillMaxSize()
                        )

                        if (isPlayerLoading) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.55f)),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    strokeWidth = 3.dp
                                )
                            }
                        }
                    } else {
                        // Graceful Fallback View inside the 16:9 slot
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("video_player_fallback_view"),
                            contentAlignment = Alignment.Center
                        ) {
                            video.resolvedThumbnailUrl?.let { thumbUrl ->
                                SubcomposeAsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(thumbUrl)
                                        .crossfade(true)
                                        .build(),
                                    contentDescription = video.title.get(language),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.65f))
                            )
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = when (language) {
                                        AppLanguage.HINDI -> "इन-ऐप प्लेबैक उपलब्ध नहीं है"
                                        AppLanguage.GUJARATI -> "ઇન-એપ પ્લેબેક ઉપલબ્ધ નથી"
                                        AppLanguage.ENGLISH -> "In-app playback is unavailable"
                                    },
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { openYouTubeExternally(context, video) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("video_fallback_open_youtube_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when (language) {
                                            AppLanguage.HINDI -> "YouTube में खोलें"
                                            AppLanguage.GUJARATI -> "YouTube માં ખોલો"
                                            AppLanguage.ENGLISH -> "Open in YouTube"
                                        },
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // Video Details & Controls Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val descText = video.description.get(language)
                    if (descText.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFF4F8FF),
                            border = BorderStroke(1.dp, AppBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = descText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = PrimaryText,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    if (video.keyTopics.isNotEmpty()) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "मुख्य विषय:"
                                AppLanguage.GUJARATI -> "મુખ્ય વિષયો:"
                                AppLanguage.ENGLISH -> "Key Topics Covered:"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryText
                        )
                        video.keyTopics.forEach { topic ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayCircle,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = topic.get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = PrimaryText
                                )
                            }
                        }
                    }

                    // Action Buttons Row (Open in YouTube + Close)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { openYouTubeExternally(context, video) },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, PrimaryBlue),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryBlue),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("video_open_external_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.HINDI -> "YouTube"
                                    AppLanguage.GUJARATI -> "YouTube"
                                    AppLanguage.ENGLISH -> "Open YouTube"
                                },
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Button(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("video_close_button")
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINDI -> "बंद करें"
                                    AppLanguage.GUJARATI -> "બંધ કરો"
                                    AppLanguage.ENGLISH -> "Close"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun YouTubeEmbeddedWebView(
    videoId: String,
    onPlayerReady: () -> Unit,
    onPlaybackUnavailable: () -> Unit,
    onOpenExternal: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mainHandler = remember { Handler(Looper.getMainLooper()) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    DisposableEffect(videoId) {
        onDispose {
            webViewRef?.let { webView ->
                runCatching {
                    webView.onPause()
                    webView.stopLoading()
                    webView.removeJavascriptInterface("CopaYouTubeBridge")
                    webView.loadUrl("about:blank")
                    webView.destroy()
                }
            }
            webViewRef = null
        }
    }

    val safeEmbedHtml = remember(videoId) { buildYouTubeEmbedHtml(videoId) }

    AndroidView(
        modifier = modifier.testTag("youtube_embedded_webview"),
        factory = { ctx ->
            runCatching {
                WebView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    setBackgroundColor(android.graphics.Color.BLACK)
                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        mediaPlaybackRequiresUserGesture = false
                        loadWithOverviewMode = true
                        useWideViewPort = true
                        mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                    }
                    addJavascriptInterface(
                        YouTubePlayerJsBridge(
                            onReady = { mainHandler.post { onPlayerReady() } },
                            onError = { mainHandler.post { onPlaybackUnavailable() } }
                        ),
                        "CopaYouTubeBridge"
                    )
                    webChromeClient = WebChromeClient()
                    webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            mainHandler.post { onPlayerReady() }
                        }

                        override fun onReceivedError(
                            view: WebView?,
                            request: WebResourceRequest?,
                            error: WebResourceError?
                        ) {
                            super.onReceivedError(view, request, error)
                            if (request?.isForMainFrame == true) {
                                mainHandler.post { onPlaybackUnavailable() }
                            }
                        }

                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            val targetUrl = request?.url?.toString().orEmpty()
                            val isAllowedEmbedUrl =
                                targetUrl.startsWith(YOUTUBE_EMBED_ORIGIN) ||
                                    targetUrl.contains("youtube.com/embed/") ||
                                    targetUrl.contains("youtube-nocookie.com/embed/")
                            if (isAllowedEmbedUrl) {
                                return false
                            }
                            if (targetUrl.startsWith("http://") || targetUrl.startsWith("https://")) {
                                mainHandler.post { onOpenExternal() }
                                return true
                            }
                            return false
                        }
                    }
                    loadDataWithBaseURL(
                        YOUTUBE_EMBED_ORIGIN,
                        safeEmbedHtml,
                        "text/html",
                        "UTF-8",
                        null
                    )
                    webViewRef = this
                }
            }.getOrElse {
                mainHandler.post { onPlaybackUnavailable() }
                android.view.View(ctx)
            }
        }
    )
}

private class YouTubePlayerJsBridge(
    private val onReady: () -> Unit,
    private val onError: () -> Unit
) {
    @JavascriptInterface
    fun onPlayerReady() {
        onReady()
    }

    @JavascriptInterface
    fun onPlayerError(errorCode: String) {
        onError()
    }
}

internal fun buildYouTubeEmbedHtml(videoId: String): String {
    val sanitizedId = videoId.filter { it.isLetterOrDigit() || it == '_' || it == '-' }
    val encodedOrigin = Uri.encode(YOUTUBE_EMBED_ORIGIN)
    return """
        <!DOCTYPE html>
        <html>
        <head>
          <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
          <style>
            html, body {
              margin: 0;
              padding: 0;
              width: 100%;
              height: 100%;
              background-color: #000000;
              overflow: hidden;
            }
            #player {
              position: fixed;
              top: 0;
              left: 0;
              width: 100%;
              height: 100%;
              border: 0;
            }
          </style>
        </head>
        <body>
          <iframe
            id="player"
            src="https://www.youtube.com/embed/$sanitizedId?autoplay=1&playsinline=1&rel=0&modestbranding=1&enablejsapi=1&origin=$encodedOrigin"
            title="YouTube video player"
            frameborder="0"
            allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
            referrerpolicy="strict-origin-when-cross-origin"
            allowfullscreen>
          </iframe>
          <script>
            window.addEventListener('message', function(event) {
              try {
                if (!event.data || typeof event.data !== 'string') return;
                var data = JSON.parse(event.data);
                if (data.event === 'onReady' && window.CopaYouTubeBridge) {
                  window.CopaYouTubeBridge.onPlayerReady();
                }
                if (data.event === 'onError' && window.CopaYouTubeBridge) {
                  window.CopaYouTubeBridge.onPlayerError(String(data.info || 'unknown'));
                }
              } catch (e) {}
            });
            var iframe = document.getElementById('player');
            iframe.addEventListener('load', function() {
              try {
                iframe.contentWindow.postMessage(JSON.stringify({ event: 'listening', id: 1 }), '*');
              } catch (e) {}
              if (window.CopaYouTubeBridge) {
                window.CopaYouTubeBridge.onPlayerReady();
              }
            });
          </script>
        </body>
        </html>
    """.trimIndent()
}

internal fun createYouTubeAppIntent(videoId: String): Intent =
    Intent(Intent.ACTION_VIEW, "vnd.youtube:$videoId".toUri()).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

internal fun createBrowserWatchIntent(watchUrl: String): Intent =
    Intent(Intent.ACTION_VIEW, watchUrl.toUri()).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

internal fun openYouTubeExternally(context: Context, video: VideoTutorial): Boolean {
    val videoId = video.youtubeVideoId
    val watchUrl = video.resolvedWatchUrl ?: return false

    if (videoId != null) {
        val youtubeAppIntent = createYouTubeAppIntent(videoId)
        val launchedYouTubeApp = runCatching {
            context.startActivity(youtubeAppIntent)
            true
        }.getOrElse { ex ->
            if (ex is ActivityNotFoundException) false else false
        }
        if (launchedYouTubeApp) return true
    }

    val browserIntent = createBrowserWatchIntent(watchUrl)
    return runCatching {
        context.startActivity(browserIntent)
        true
    }.getOrDefault(false)
}
