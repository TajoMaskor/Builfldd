package com.astra.chat.ui.components

import android.os.Build
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.astra.chat.ui.theme.AstraStroke
import com.astra.chat.ui.theme.AstraSurfaceHi

private val supportsBlur = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

/**
 * Стеклянная поверхность: полупрозрачная заливка + hairline-обводка
 * + необязательный blur собственного содержимого.
 */
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(28.dp),
    tint: Color = Color.White.copy(alpha = 0.055f),
    borderColor: Color = AstraStroke,
    blurRadius: Dp = 0.dp,
    borderWidth: Dp = 0.7.dp,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(shape)
            .then(if (blurRadius > 0.dp && supportsBlur) Modifier.blur(blurRadius) else Modifier)
            .background(tint, shape)
            .border(borderWidth, borderColor, shape)
    ) {
        content()
    }
}

/**
 * Тот же «стеклянный» слой, но размывает то, что ПОД ним
 * (backdrop-эффект на API 31+), с fallback на плотную полупрозрачную заливку.
 */
@Composable
fun FrostedBackdrop(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(28.dp),
    scrim: Color = Color(0xFF0B0D14).copy(alpha = 0.72f),
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(scrim, scrim.copy(alpha = 0.62f))
                ),
                shape
            )
            .border(0.7.dp, AstraStroke, shape)
    ) {
        content()
    }
}

/**
 * Мягкое свечение (glow) под элементом — как в MIUI/HyperOS.
 */
fun Modifier.glow(
    color: Color,
    radius: Dp = 28.dp,
    strength: Float = 0.45f
): Modifier = this.drawBehind {
    drawCircle(
        color = color.copy(alpha = strength),
        radius = radius.toPx(),
        center = Offset(size.width / 2f, size.height / 2f)
    )
}

/** Верхняя «шапка» с градиентным свечением (frosted header). */
@Composable
fun GlowHeader(
    modifier: Modifier = Modifier,
    accent: Color,
    content: @Composable () -> Unit
) {
    val alpha by animateFloatAsState(1f, label = "glowHeader")
    Box(
        modifier = modifier
            .drawBehind {
                drawRect(
                    brush = Brush.verticalGradient(
                        listOf(
                            accent.copy(alpha = 0.20f * alpha),
                            accent.copy(alpha = 0.04f * alpha),
                            Color.Transparent
                        )
                    )
                )
            }
    ) { content() }
}

/** Фон приложения: многослойные «пузыри» градиента (живой, MIUI-стиль). */
@Composable
fun AuroraBackground(
    modifier: Modifier = Modifier,
    accentA: Color = com.astra.chat.ui.theme.AstraViolet,
    accentB: Color = com.astra.chat.ui.theme.AstraCyan,
    accentC: Color = com.astra.chat.ui.theme.AstraPink,
    content: @Composable () -> Unit
) {
    Box(modifier = modifier.fillMaxSize().background(com.astra.chat.ui.theme.AstraBg)) {
        Box(
            Modifier
                .fillMaxSize()
                .drawBehind {
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(accentA.copy(alpha = 0.30f), Color.Transparent),
                            center = Offset(size.width * 0.18f, size.height * 0.12f),
                            radius = size.minDimension * 0.75f
                        ),
                        radius = size.minDimension * 0.75f,
                        center = Offset(size.width * 0.18f, size.height * 0.12f)
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(accentB.copy(alpha = 0.22f), Color.Transparent),
                            center = Offset(size.width * 0.92f, size.height * 0.34f),
                            radius = size.minDimension * 0.7f
                        ),
                        radius = size.minDimension * 0.7f,
                        center = Offset(size.width * 0.92f, size.height * 0.34f)
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(accentC.copy(alpha = 0.16f), Color.Transparent),
                            center = Offset(size.width * 0.50f, size.height * 0.92f),
                            radius = size.minDimension * 0.8f
                        ),
                        radius = size.minDimension * 0.8f,
                        center = Offset(size.width * 0.50f, size.height * 0.92f)
                    )
                }
        )
        content()
    }
}

/** Верхняя «шапка» приложения с блюром и Hairline-разделителем. */
@Composable
fun GlassTopBar(
    modifier: Modifier = Modifier,
    height: Dp = 52.dp,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        com.astra.chat.ui.theme.AstraBgElevated.copy(alpha = 0.86f),
                        com.astra.chat.ui.theme.AstraBgElevated.copy(alpha = 0.55f),
                        Color.Transparent
                    )
                )
            )
    ) { content() }
}
