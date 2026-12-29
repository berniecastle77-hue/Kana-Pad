package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GridStyle
import com.example.data.model.StrokePathData
import com.example.ui.theme.JapaneseGlyphFont
import kotlin.math.hypot

data class DrawnStroke(
    val points: List<Offset>,
    val color: Color,
    val widthPx: Float
)

data class StrokeEvaluation(
    val stars: Int,
    val accuracyPercent: Int,
    val feedback: String
)

fun evaluateUserStrokes(
    drawnStrokes: List<DrawnStroke>,
    guideStrokes: List<StrokePathData>
): StrokeEvaluation {
    if (drawnStrokes.isEmpty()) {
        return StrokeEvaluation(0, 0, "Dibuja al menos un trazo antes de evaluar.")
    }
    if (guideStrokes.isEmpty()) {
        return StrokeEvaluation(2, 85, "¡Buen trazo libre! Sigue practicando la forma.")
    }

    val countDiff = kotlin.math.abs(drawnStrokes.size - guideStrokes.size)
    val countScore = (1f - (countDiff.toFloat() / guideStrokes.size.coerceAtLeast(1))).coerceIn(0f, 1f)

    var proximitySum = 0f
    guideStrokes.forEachIndexed { idx, guide ->
        val gStart = guide.points.first()
        val gEnd = guide.points.last()
        val candidate = drawnStrokes.getOrNull(idx)
        val bestDist = if (candidate != null) {
            val dStart = hypot(candidate.points.first().x - gStart.x, candidate.points.first().y - gStart.y)
            val dEnd = hypot(candidate.points.last().x - gEnd.x, candidate.points.last().y - gEnd.y)
            (dStart + dEnd) / 2f
        } else {
            drawnStrokes.minOf { ds ->
                val dStart = hypot(ds.points.first().x - gStart.x, ds.points.first().y - gStart.y)
                val dEnd = hypot(ds.points.last().x - gEnd.x, ds.points.last().y - gEnd.y)
                (dStart + dEnd) / 2f
            }
        }
        proximitySum += (1f - (bestDist / 0.55f)).coerceIn(0f, 1f)
    }
    val proximityScore = proximitySum / guideStrokes.size

    val allUserPts = drawnStrokes.flatMap { it.points }
    var covered = 0
    var totalGuidePts = 0
    guideStrokes.forEach { guide ->
        guide.points.forEach { gp ->
            totalGuidePts++
            val hit = allUserPts.any { up -> hypot(up.x - gp.x, up.y - gp.y) <= 0.16f }
            if (hit) covered++
        }
    }
    val coverageScore = if (totalGuidePts > 0) covered.toFloat() / totalGuidePts else 0.7f

    val finalScore = (countScore * 0.25f + proximityScore * 0.35f + coverageScore * 0.40f)
    val percent = (finalScore * 100f).toInt().coerceIn(20, 100)

    return when {
        percent >= 74 -> StrokeEvaluation(3, percent, "¡Excelente trazo! Sello hanko perfecto.")
        percent >= 48 -> StrokeEvaluation(2, percent, "¡Muy bien! Cuida el inicio de cada trazo.")
        else -> StrokeEvaluation(1, percent, "Buen intento. Observa la guía y vuelve a trazar.")
    }
}

@Composable
fun JapanesePracticeCanvas(
    modifier: Modifier = Modifier,
    glyphTemplate: String = "",
    guideStrokes: List<StrokePathData> = emptyList(),
    drawnStrokes: List<DrawnStroke>,
    activeStrokePoints: List<Offset>,
    brushColor: Color,
    brushWidthDp: Float,
    gridStyle: GridStyle = GridStyle.GENKOYOSHI,
    showTemplate: Boolean = true,
    showStrokeNumbers: Boolean = true,
    templateAlpha: Float = 0.20f,
    playAnimationTrigger: Int = 0,
    isSquare: Boolean = true,
    onStrokeStart: (Offset) -> Unit,
    onStrokeDrag: (Offset) -> Unit,
    onStrokeEnd: () -> Unit
) {
    val gridLineColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    val borderColor = MaterialTheme.colorScheme.outline
    val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
    val guideColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
    val accentRed = MaterialTheme.colorScheme.primary
    val onBgColor = MaterialTheme.colorScheme.onSurface

    val animProgress = remember { Animatable(0f) }

    LaunchedEffect(playAnimationTrigger, glyphTemplate) {
        if (playAnimationTrigger > 0 && guideStrokes.isNotEmpty()) {
            animProgress.snapTo(0f)
            val durationMs = (guideStrokes.size * 580).coerceIn(800, 3800)
            animProgress.animateTo(
                targetValue = guideStrokes.size.toFloat(),
                animationSpec = tween(durationMillis = durationMs, easing = LinearEasing)
            )
        } else {
            animProgress.snapTo(0f)
        }
    }

    val shape = RoundedCornerShape(24.dp)
    val containerModifier = modifier
        .then(if (isSquare) Modifier.aspectRatio(1f) else Modifier)
        .clip(shape)
        .background(surfaceBg)
        .border(1.5.dp, borderColor, shape)

    Box(
        modifier = containerModifier,
        contentAlignment = Alignment.Center
    ) {
        if (showTemplate && glyphTemplate.isNotBlank()) {
            Text(
                text = glyphTemplate,
                fontFamily = JapaneseGlyphFont,
                fontWeight = FontWeight.Normal,
                fontSize = 196.sp,
                textAlign = TextAlign.Center,
                color = onBgColor,
                modifier = Modifier
                    .alpha(templateAlpha)
                    .padding(12.dp)
            )
        }

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(brushColor, brushWidthDp) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            val norm = Offset(
                                (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f),
                                (offset.y / size.height.coerceAtLeast(1)).coerceIn(0f, 1f)
                            )
                            onStrokeStart(norm)
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            val norm = Offset(
                                (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f),
                                (change.position.y / size.height.coerceAtLeast(1)).coerceIn(0f, 1f)
                            )
                            onStrokeDrag(norm)
                        },
                        onDragEnd = { onStrokeEnd() },
                        onDragCancel = { onStrokeEnd() }
                    )
                }
        ) {
            drawPracticeGrid(gridStyle, gridLineColor)

            if (showTemplate && guideStrokes.isNotEmpty()) {
                guideStrokes.forEachIndexed { idx, stroke ->
                    val path = buildSmoothPath(stroke.points, size.width, size.height)
                    drawPath(
                        path = path,
                        color = guideColor,
                        style = Stroke(
                            width = 6.dp.toPx(),
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                        )
                    )
                    if (showStrokeNumbers) {
                        val origin = stroke.points.first()
                        val ox = origin.x * size.width
                        val oy = origin.y * size.height
                        val isNextStroke = idx == drawnStrokes.size
                        val badgeColor = if (isNextStroke) accentRed else accentRed.copy(alpha = 0.72f)
                        drawCircle(
                            color = badgeColor,
                            radius = (if (isNextStroke) 12.dp else 10.dp).toPx(),
                            center = Offset(ox, oy)
                        )
                        drawContext.canvas.nativeCanvas.apply {
                            val textPaint = android.graphics.Paint().apply {
                                color = android.graphics.Color.WHITE
                                textSize = (if (isNextStroke) 12.sp else 10.sp).toPx()
                                textAlign = android.graphics.Paint.Align.CENTER
                                isFakeBoldText = true
                                isAntiAlias = true
                            }
                            val textOffset = (textPaint.descent() + textPaint.ascent()) / 2f
                            drawText("${idx + 1}", ox, oy - textOffset, textPaint)
                        }
                    }
                }
            }

            val progressVal = animProgress.value
            if (progressVal > 0f && guideStrokes.isNotEmpty()) {
                val measure = PathMeasure()
                guideStrokes.forEachIndexed { idx, stroke ->
                    val localProgress = (progressVal - idx).coerceIn(0f, 1f)
                    if (localProgress > 0f) {
                        val fullPath = buildSmoothPath(stroke.points, size.width, size.height)
                        measure.setPath(fullPath, false)
                        val segmentPath = Path()
                        val segLen = measure.length * localProgress
                        measure.getSegment(0f, segLen, segmentPath, true)
                        drawPath(
                            path = segmentPath,
                            color = accentRed.copy(alpha = 0.85f),
                            style = Stroke(
                                width = 13.dp.toPx(),
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                        if (localProgress < 0.99f) {
                            val headPos = measure.getPosition(segLen)
                            drawCircle(
                                color = Color.White,
                                radius = 7.dp.toPx(),
                                center = headPos
                            )
                            drawCircle(
                                color = accentRed,
                                radius = 4.5.dp.toPx(),
                                center = headPos
                            )
                        }
                    }
                }
            }

            drawnStrokes.forEach { stroke ->
                val path = buildSmoothPath(stroke.points, size.width, size.height)
                drawPath(
                    path = path,
                    color = stroke.color,
                    style = Stroke(
                        width = stroke.widthPx.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }

            if (activeStrokePoints.size >= 2) {
                val livePath = buildSmoothPath(activeStrokePoints, size.width, size.height)
                drawPath(
                    path = livePath,
                    color = brushColor,
                    style = Stroke(
                        width = brushWidthDp.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            } else if (activeStrokePoints.size == 1) {
                val pt = activeStrokePoints.first()
                drawCircle(
                    color = brushColor,
                    radius = (brushWidthDp / 2f).dp.toPx(),
                    center = Offset(pt.x * size.width, pt.y * size.height)
                )
            }
        }
    }
}

private fun DrawScope.drawPracticeGrid(style: GridStyle, color: Color) {
    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
    val thin = 1.dp.toPx()
    when (style) {
        GridStyle.GENKOYOSHI -> {
            val midX = size.width / 2f
            val midY = size.height / 2f
            drawLine(color, Offset(midX, 0f), Offset(midX, size.height), strokeWidth = thin * 1.2f, pathEffect = dash)
            drawLine(color, Offset(0f, midY), Offset(size.width, midY), strokeWidth = thin * 1.2f, pathEffect = dash)
            drawLine(color.copy(alpha = 0.25f), Offset(0f, 0f), Offset(size.width, size.height), strokeWidth = thin, pathEffect = dash)
            drawLine(color.copy(alpha = 0.25f), Offset(size.width, 0f), Offset(0f, size.height), strokeWidth = thin, pathEffect = dash)
        }
        GridStyle.CROSSHAIR -> {
            val midX = size.width / 2f
            val midY = size.height / 2f
            drawLine(color, Offset(midX, 0f), Offset(midX, size.height), strokeWidth = thin, pathEffect = dash)
            drawLine(color, Offset(0f, midY), Offset(size.width, midY), strokeWidth = thin, pathEffect = dash)
        }
        GridStyle.LINED -> {
            val step = size.height / 5f
            for (i in 1..4) {
                drawLine(color.copy(alpha = 0.45f), Offset(0f, step * i), Offset(size.width, step * i), strokeWidth = thin)
            }
        }
        GridStyle.BLANK -> Unit
    }
}

fun buildSmoothPath(points: List<Offset>, width: Float, height: Float): Path {
    val path = Path()
    if (points.isEmpty()) return path
    val first = Offset(points.first().x * width, points.first().y * height)
    path.moveTo(first.x, first.y)
    if (points.size == 1) {
        path.lineTo(first.x + 0.5f, first.y + 0.5f)
        return path
    }
    for (i in 1 until points.size) {
        val prev = Offset(points[i - 1].x * width, points[i - 1].y * height)
        val curr = Offset(points[i].x * width, points[i].y * height)
        val mid = Offset((prev.x + curr.x) / 2f, (prev.y + curr.y) / 2f)
        path.quadraticTo(prev.x, prev.y, mid.x, mid.y)
    }
    val last = Offset(points.last().x * width, points.last().y * height)
    path.lineTo(last.x, last.y)
    return path
}
