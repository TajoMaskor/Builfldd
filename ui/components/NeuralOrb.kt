package com.astra.chat.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.astra.chat.ui.theme.AstraCyan
import com.astra.chat.ui.theme.AstraPink
import com.astra.chat.ui.theme.AstraViolet
import kotlin.math.cos
import kotlin.math.sin

/**
 * Анимированная «нейронная сфера» — индикатор работы модели.
 * Три вращающихся орбиты + пульсирующее ядро.
 */
@Composable
fun NeuralOrb(
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
    active: Boolean = true,
    primary: Color = AstraViolet,
    secondary: Color = AstraCyan
) {
    val transition = rememberInfiniteTransition(label = "orb")
    val spin by transition.animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing)),
        label = "spin"
    )
    val spin2 by transition.animateFloat(
        initialValue = 360f, targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(3100, easing = LinearEasing)),
        label = "spin2"
    )
    val pulse by transition.animateFloat(
        initialValue = 0.86f, targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            tween(1500, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(size)) {
            val r = this.size.minDimension / 2f
            val c = Offset(this.size.width / 2f, this.size.height / 2f)

            // Ядро
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(
                        secondary.copy(alpha = 0.95f),
                        primary.copy(alpha = 0.85f),
                        primary.copy(alpha = 0f)
                    ),
                    center = c,
                    radius = r * 0.62f * pulse
                ),
                radius = r * 0.62f * pulse,
                center = c
            )

            if (active) {
                // Орбита 1
                val p1 = spin * (Math.PI / 180.0).toFloat()
                val o1 = Offset(c.x + cos(p1) * r * 0.78f, c.y + sin(p1) * r * 0.78f)
                drawCircle(color = primary, radius = r * 0.13f, center = o1)
                // Орбита 2
                val p2 = spin2 * (Math.PI / 180.0).toFloat()
                val o2 = Offset(c.x + cos(p2) * r * 0.55f, c.y + sin(p2) * r * 0.55f)
                drawCircle(color = secondary, radius = r * 0.10f, center = o2)
                // Орбита 3
                val p3 = (spin * 1.7f) * (Math.PI / 180.0).toFloat()
                val o3 = Offset(c.x + cos(p3) * r * 0.34f, c.y + sin(p3) * r * 0.34f)
                drawCircle(color = AstraPink, radius = r * 0.08f, center = o3)
            }

            // Кольцо
            drawCircle(
                brush = Brush.sweepGradient(
                    listOf(primary.copy(alpha = 0f), primary.copy(alpha = 0.7f), secondary.copy(alpha = 0f))
                ),
                radius = r * 0.92f,
                center = c,
                style = Stroke(width = r * 0.06f)
            )
        }
    }
}
