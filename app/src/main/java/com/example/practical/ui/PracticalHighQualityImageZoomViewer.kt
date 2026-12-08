package com.example.practical.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FitScreen
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import coil.size.Size
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * High-Quality Fullscreen Image Zoom Viewer for Practical Section Educational Images.
 *
 * Capabilities:
 * 1. Fullscreen interactive modal loaded in highest original resolution (Size.ORIGINAL).
 * 2. Pinch-to-zoom using two fingers (1x to 5x magnification).
 * 3. Double-tap to zoom in (2.5x) and double-tap again to reset to 1x.
 * 4. Smooth panning and repositioning when zoomed in with boundary constraints.
 * 5. On-screen floating controls: Zoom In (+), Zoom Out (-), Reset (1x) with percentage indicator.
 * 6. Preserves natural aspect ratio (ContentScale.Fit) without stretching, cropping, or distortion.
 * 7. Android BackHandler: resets zoom if magnified, or closes viewer if at 1x.
 * 8. Trilingual captions and interactive gesture hints (English, Hindi, Gujarati).
 */
@Composable
fun PracticalHighQualityImageZoomViewer(
    imagePath: String,
    caption: LocalizedText,
    language: AppLanguage,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // Animatable zoom and pan states for buttery-smooth animations
    val scaleAnim = remember { Animatable(1f) }
    val offsetXAnim = remember { Animatable(0f) }
    val offsetYAnim = remember { Animatable(0f) }

    // Android back handler: if zoomed in, reset zoom; if at 1x, close dialog
    BackHandler {
        if (scaleAnim.value > 1.05f) {
            coroutineScope.launch {
                scaleAnim.animateTo(1f, tween(250, easing = FastOutSlowInEasing))
                offsetXAnim.animateTo(0f, tween(250, easing = FastOutSlowInEasing))
                offsetYAnim.animateTo(0f, tween(250, easing = FastOutSlowInEasing))
            }
        } else {
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        BoxWithConstraints(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.96f))
                .testTag("practical_high_quality_zoom_viewer")
        ) {
            val containerWidthPx = constraints.maxWidth.toFloat()
            val containerHeightPx = constraints.maxHeight.toFloat()

            // Main Interactive Zoomable Canvas
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        // Double-tap gesture handling
                        detectTapGestures(
                            onDoubleTap = { tapOffset ->
                                coroutineScope.launch {
                                    if (scaleAnim.value > 1.1f) {
                                        // Reset back to original 1x view
                                        scaleAnim.animateTo(1f, tween(250, easing = FastOutSlowInEasing))
                                        offsetXAnim.animateTo(0f, tween(250, easing = FastOutSlowInEasing))
                                        offsetYAnim.animateTo(0f, tween(250, easing = FastOutSlowInEasing))
                                    } else {
                                        // Zoom in to 2.5x centered around tap
                                        val targetScale = 2.5f
                                        val targetX = (containerWidthPx / 2f - tapOffset.x) * (targetScale - 1f)
                                        val targetY = (containerHeightPx / 2f - tapOffset.y) * (targetScale - 1f)
                                        val maxClampX = (containerWidthPx * (targetScale - 1f) / 2f).coerceAtLeast(0f)
                                        val maxClampY = (containerHeightPx * (targetScale - 1f) / 2f).coerceAtLeast(0f)

                                        launch { scaleAnim.animateTo(targetScale, tween(280, easing = FastOutSlowInEasing)) }
                                        launch { offsetXAnim.animateTo(targetX.coerceIn(-maxClampX, maxClampX), tween(280, easing = FastOutSlowInEasing)) }
                                        launch { offsetYAnim.animateTo(targetY.coerceIn(-maxClampY, maxClampY), tween(280, easing = FastOutSlowInEasing)) }
                                    }
                                }
                            },
                            onTap = {
                                // If at 1x, tapping the background dismisses
                                if (scaleAnim.value <= 1.05f) {
                                    onDismiss()
                                }
                            }
                        )
                    }
                    .pointerInput(Unit) {
                        // Pinch-to-zoom and Pan gesture handling
                        detectTransformGestures { centroid, pan, zoom, _ ->
                            coroutineScope.launch {
                                val currentScale = scaleAnim.value
                                val newScale = (currentScale * zoom).coerceIn(1f, 5f)
                                scaleAnim.snapTo(newScale)

                                if (newScale > 1f) {
                                    val maxClampX = (containerWidthPx * (newScale - 1f) / 2f).coerceAtLeast(0f)
                                    val maxClampY = (containerHeightPx * (newScale - 1f) / 2f).coerceAtLeast(0f)
                                    val newOffsetX = (offsetXAnim.value + pan.x).coerceIn(-maxClampX, maxClampX)
                                    val newOffsetY = (offsetYAnim.value + pan.y).coerceIn(-maxClampY, maxClampY)
                                    offsetXAnim.snapTo(newOffsetX)
                                    offsetYAnim.snapTo(newOffsetY)
                                } else {
                                    offsetXAnim.snapTo(0f)
                                    offsetYAnim.snapTo(0f)
                                }
                            }
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                // High-Resolution Image Renderer
                SubcomposeAsyncImage(
                    model = remember(imagePath) {
                        ImageRequest.Builder(context)
                            .data(imagePath)
                            .size(Size.ORIGINAL) // Load highest resolution asset without downsampling
                            .crossfade(true)
                            .build()
                    },
                    contentDescription = caption.get(language),
                    contentScale = ContentScale.Fit, // Preserves natural aspect ratio without cropping/stretching
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 70.dp)
                        .graphicsLayer {
                            scaleX = scaleAnim.value
                            scaleY = scaleAnim.value
                            translationX = offsetXAnim.value
                            translationY = offsetYAnim.value
                        }
                        .testTag("zoomable_image_target"),
                    loading = {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = Color.White, strokeWidth = 3.dp)
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Loading original image...",
                                    color = Color.White.copy(alpha = 0.8f),
                                    fontSize = 12.sp
                                )
                            }
                        }
                    },
                    error = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .background(Color(0xFF1E293B), RoundedCornerShape(12.dp))
                                .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "⚠️ Image Unavailable",
                                    color = Color(0xFFFCA5A5),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = caption.get(language),
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                )
            }

            // Top Header Bar: Caption, Zoom Badge & Close Button
            Surface(
                color = Color.Black.copy(alpha = 0.75f),
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("zoom_viewer_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = caption.get(language),
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            ),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "HD ORIGINAL",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF38BDF8),
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "• ${(scaleAnim.value * 100).roundToInt()}%",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .testTag("zoom_viewer_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close Viewer",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Floating Interactive Zoom Controls (Bottom Center)
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Interactive Buttons Bar
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color(0xFF0F172A).copy(alpha = 0.9f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                    shadowElevation = 8.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Zoom Out (-) Button
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    val newScale = (scaleAnim.value - 0.5f).coerceAtLeast(1f)
                                    scaleAnim.animateTo(newScale, tween(200, easing = FastOutSlowInEasing))
                                    if (newScale <= 1f) {
                                        offsetXAnim.animateTo(0f, tween(200))
                                        offsetYAnim.animateTo(0f, tween(200))
                                    }
                                }
                            },
                            enabled = scaleAnim.value > 1.05f,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(if (scaleAnim.value > 1.05f) Color.White.copy(alpha = 0.15f) else Color.Transparent)
                                .testTag("zoom_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = "Zoom Out",
                                tint = if (scaleAnim.value > 1.05f) Color.White else Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Reset to 1x Button
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (scaleAnim.value > 1.05f) PrimaryBlue else Color.White.copy(alpha = 0.12f),
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    coroutineScope.launch {
                                        scaleAnim.animateTo(1f, tween(250, easing = FastOutSlowInEasing))
                                        offsetXAnim.animateTo(0f, tween(250, easing = FastOutSlowInEasing))
                                        offsetYAnim.animateTo(0f, tween(250, easing = FastOutSlowInEasing))
                                    }
                                }
                                .testTag("zoom_reset_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FitScreen,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${(scaleAnim.value * 100).roundToInt()}%",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 11.5.sp
                                    )
                                )
                            }
                        }

                        // Zoom In (+) Button
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    val newScale = (scaleAnim.value + 0.5f).coerceAtMost(5f)
                                    scaleAnim.animateTo(newScale, tween(200, easing = FastOutSlowInEasing))
                                }
                            },
                            enabled = scaleAnim.value < 5f,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(if (scaleAnim.value < 5f) Color.White.copy(alpha = 0.15f) else Color.Transparent)
                                .testTag("zoom_in_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Zoom In",
                                tint = if (scaleAnim.value < 5f) Color.White else Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Helpful gesture prompt
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "ज़ूम करने के लिए पिंच या डबल टैप करें • मूव करने के लिए ड्रैग करें"
                        AppLanguage.GUJARATI -> "ઝૂમ કરવા માટે પિંચ અથવા ડબલ ટેપ કરો • ખસેડવા માટે ડ્રેગ કરો"
                        AppLanguage.ENGLISH -> "Pinch or double-tap to zoom • Drag to pan"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 10.5.sp
                    ),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
