package com.prismcrew.translate.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.backend.TranslateBackend
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun LoadingScreen(onLoadingFinished: (pingMs: String) -> Unit) {
    var progress by remember { mutableFloatStateOf(0.15f) }
    var statusText by remember { mutableStateOf("Çekirdek modüller başlatılıyor...") }
    var hasError by remember { mutableStateOf(false) }
    var retryTrigger by remember { mutableIntStateOf(0) }

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
        label = "progress_anim"
    )

    var isVisible by remember { mutableStateOf(false) }
    val entryAlpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(600),
        label = "entry_alpha"
    )

    LaunchedEffect(retryTrigger) {
        isVisible = true
        hasError = false
        progress = 0.25f
        statusText = "Dil veri tabanı ve gizlilik filtresi doğrulanıyor (${TranslateBackend.supportedLanguages.size} dil)..."
        delay(250)

        progress = 0.60f
        statusText = "Çeviri sunucusu gecikmesi (Ping) ölçülüyor..."

        val pingResult = TranslateBackend.pingServer()
        pingResult.onSuccess { ms ->
            progress = 1.0f
            statusText = "Bağlantı kuruldu (${ms}ms) • Sistem hazır"
            delay(350)
            onLoadingFinished("${ms}ms")
        }
        pingResult.onFailure {
            progress = 0.60f
            hasError = true
            statusText = "Bağlantı kurulamadı. Tekrar denemek için ekrana dokunun."
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "prism_universe")

    val outerRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "outer_rotation"
    )

    val innerRotation by infiniteTransition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "inner_rotation"
    )

    val orbitAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbit_angle"
    )

    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "prism_pulse"
    )

    val gridOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 48f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "grid_shift"
    )

    val cyan = Color(0xFF00E5FF)
    val purple = Color(0xFF7C4DFF)
    val pink = Color(0xFFFF2A85)
    val deepBg = Color(0xFF07090E)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(deepBg)
            .alpha(entryAlpha)
            .clickable(enabled = hasError) { retryTrigger++ }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        purple.copy(alpha = 0.16f),
                        cyan.copy(alpha = 0.06f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = size.minDimension * 0.65f
                ),
                radius = size.minDimension * 0.65f,
                center = center
            )

            val step = 48.dp.toPx()
            val shift = (gridOffset / 48f) * step
            val lineColor = Color.White.copy(alpha = 0.035f)

            var x = shift - step
            while (x < size.width) {
                drawLine(lineColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
                x += step
            }
            var y = shift - step
            while (y < size.height) {
                drawLine(lineColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
                y += step
            }
        }
                Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.size(210.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val c = Offset(size.width / 2f, size.height / 2f)
                    val maxR = size.minDimension / 2f

                    rotate(outerRotation, pivot = c) {
                        drawArc(
                            brush = Brush.sweepGradient(
                                listOf(Color.Transparent, cyan, purple, pink, Color.Transparent),
                                c
                            ),
                            startAngle = 0f,
                            sweepAngle = 290f,
                            useCenter = false,
                            topLeft = Offset(c.x - maxR * 0.88f, c.y - maxR * 0.88f),
                            size = Size(maxR * 1.76f, maxR * 1.76f),
                            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }

                    rotate(innerRotation, pivot = c) {
                        drawArc(
                            brush = Brush.sweepGradient(
                                listOf(Color.Transparent, pink, cyan, Color.Transparent),
                                c
                            ),
                            startAngle = 90f,
                            sweepAngle = 220f,
                            useCenter = false,
                            topLeft = Offset(c.x - maxR * 0.68f, c.y - maxR * 0.68f),
                            size = Size(maxR * 1.36f, maxR * 1.36f),
                            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }

                    val orbitR = maxR * 0.78f
                    val p1X = c.x + orbitR * cos(orbitAngle)
                    val p1Y = c.y + orbitR * sin(orbitAngle)
                    drawCircle(color = cyan, radius = 3.5.dp.toPx(), center = Offset(p1X, p1Y))
                    drawCircle(color = cyan.copy(alpha = 0.3f), radius = 8.dp.toPx(), center = Offset(p1X, p1Y))

                    val p2X = c.x + orbitR * cos(orbitAngle + PI.toFloat())
                    val p2Y = c.y + orbitR * sin(orbitAngle + PI.toFloat())
                    drawCircle(color = pink, radius = 3.dp.toPx(), center = Offset(p2X, p2Y))
                    drawCircle(color = pink.copy(alpha = 0.3f), radius = 7.dp.toPx(), center = Offset(p2X, p2Y))

                    val triSize = maxR * 0.38f * pulse
                    val topVertex = Offset(c.x, c.y - triSize)
                    val rightVertex = Offset(c.x + triSize * 0.92f, c.y + triSize * 0.75f)
                    val leftVertex = Offset(c.x - triSize * 0.92f, c.y + triSize * 0.75f)

                    drawLine(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color.Transparent, Color.White.copy(alpha = 0.75f)),
                            startX = c.x - maxR * 0.62f,
                            endX = c.x - triSize * 0.42f
                        ),
                        start = Offset(c.x - maxR * 0.62f, c.y + triSize * 0.12f),
                        end = Offset(c.x - triSize * 0.42f, c.y - triSize * 0.05f),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    val spectrumColors = listOf(cyan, purple, pink)
                    spectrumColors.forEachIndexed { idx, col ->
                        val spread = (idx - 1) * 10.dp.toPx()
                        drawLine(
                            brush = Brush.horizontalGradient(
                                colors = listOf(col.copy(alpha = 0.85f), Color.Transparent),
                                startX = c.x + triSize * 0.42f,
                                endX = c.x + maxR * 0.64f
                            ),
                            start = Offset(c.x + triSize * 0.42f, c.y - triSize * 0.05f),
                            end = Offset(c.x + maxR * 0.64f, c.y + triSize * 0.12f + spread),
                            strokeWidth = 2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }

                    val prismPath = Path().apply {
                        moveTo(topVertex.x, topVertex.y)
                        lineTo(rightVertex.x, rightVertex.y)
                        lineTo(leftVertex.x, leftVertex.y)
                        close()
                    }

                    drawPath(
                        path = prismPath,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                cyan.copy(alpha = 0.25f),
                                purple.copy(alpha = 0.35f),
                                pink.copy(alpha = 0.20f)
                            ),
                            start = topVertex,
                            end = rightVertex
                        )
                    )

                    drawPath(
                        path = prismPath,
                        brush = Brush.linearGradient(
                            colors = listOf(Color.White, cyan, purple),
                            start = topVertex,
                            end = rightVertex
                        ),
                        style = Stroke(width = 2.2.dp.toPx(), join = StrokeJoin.Round)
                    )

                    drawLine(
                        color = Color.White.copy(alpha = 0.35f),
                        start = topVertex,
                        end = Offset(c.x, c.y + triSize * 0.75f),
                        strokeWidth = 1.dp.toPx()
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "PRISM TRANSLATE",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(purple.copy(alpha = 0.18f))
                    .border(1.dp, purple.copy(alpha = 0.45f), CircleShape)
                    .padding(horizontal = 12.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "v1.0.0 • NEURAL ENGINE",
                    color = cyan,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.5.sp
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            Box(
                modifier = Modifier
                    .width(220.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.08f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (hasError) Brush.horizontalGradient(listOf(pink, pink))
                            else Brush.horizontalGradient(listOf(cyan, purple, pink))
                        )
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            AnimatedContent(
                targetState = statusText,
                transitionSpec = {
                    fadeIn(animationSpec = tween(250)) togetherWith fadeOut(animationSpec = tween(250))
                },
                label = "status_text"
            ) { currentMessage ->
                Text(
                    text = currentMessage,
                    color = if (hasError) pink else Color(0xFF94A3B8),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    letterSpacing = 0.5.sp
                )
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "⭐ Powered By Prism Crew ⭐",
                color = Color(0xFF64748B),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.2.sp
            )
        }
    }
}
