package com.astra.chat.ui.animations

import androidx.compose.animation.core.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset

/** iOS-подобный «пружинистый» spring. */
val IosSpring: SpringSpec<Float> = spring(
    dampingRatio = 0.82f,
    stiffness = 380f
)

val IosSpringOffset: SpringSpec<IntOffset> = spring(
    dampingRatio = 0.85f,
    stiffness = 320f
)

val IosSpringDp: SpringSpec<androidx.compose.ui.unit.Dp> = spring(
    dampingRatio = 0.78f,
    stiffness = 420f
)

/** Плавный fade-through, как в iOS 15+ */
val FadeThroughSpec: FiniteAnimationSpec<Float> = tween(220, easing = FastOutSlowInEasing)

/** Кривая «пружины» для iOS-стиля (похожа на нативную UIView.animate) */
val IosEase = CubicBezierEasing(0.32f, 0.72f, 0f, 1f)

/** Длительность появления карточек списка */
const val ItemStaggerMs = 45

@Composable
fun rememberIosTween(durationMs: Int = 300): FiniteAnimationSpec<Float> =
    remember { tween(durationMs, easing = IosEase) }

/** Расширенные цвета для glow-эффекта */
fun Color.glowColor(): Color = copy(alpha = 0.35f)
