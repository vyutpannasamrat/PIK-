package com.pik.core.designsystem

import android.provider.Settings
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

/**
 * Motion and reduced-motion utilities for Pik.
 * Respects Android's ANIMATOR_DURATION_SCALE accessibility setting.
 */
object PikMotion {
    const val ENTER_DURATION_MS = 220
    const val EXIT_DURATION_MS = 160
    const val STATE_FADE_MS = 160

    fun forwardEnter(reduceMotion: Boolean): EnterTransition =
        if (reduceMotion) EnterTransition.None
        else fadeIn(tween(ENTER_DURATION_MS, easing = FastOutSlowInEasing)) +
            slideInHorizontally(tween(ENTER_DURATION_MS, easing = FastOutSlowInEasing)) { it / 10 }

    fun forwardExit(reduceMotion: Boolean): ExitTransition =
        if (reduceMotion) ExitTransition.None
        else fadeOut(tween(EXIT_DURATION_MS, easing = FastOutSlowInEasing)) +
            slideOutHorizontally(tween(EXIT_DURATION_MS, easing = FastOutSlowInEasing)) { -it / 14 }

    fun popEnter(reduceMotion: Boolean): EnterTransition =
        if (reduceMotion) EnterTransition.None
        else fadeIn(tween(ENTER_DURATION_MS, easing = FastOutSlowInEasing)) +
            slideInHorizontally(tween(ENTER_DURATION_MS, easing = FastOutSlowInEasing)) { -it / 10 }

    fun popExit(reduceMotion: Boolean): ExitTransition =
        if (reduceMotion) ExitTransition.None
        else fadeOut(tween(EXIT_DURATION_MS, easing = FastOutSlowInEasing)) +
            slideOutHorizontally(tween(EXIT_DURATION_MS, easing = FastOutSlowInEasing)) { it / 10 }

    fun stateContentTransform(reduceMotion: Boolean): ContentTransform =
        if (reduceMotion) {
            EnterTransition.None togetherWith ExitTransition.None
        } else {
            fadeIn(tween(STATE_FADE_MS, easing = FastOutSlowInEasing)) togetherWith
                fadeOut(tween(EXIT_DURATION_MS, easing = FastOutSlowInEasing))
        }

    fun <T> tabAnimationSpec(reduceMotion: Boolean) =
        if (reduceMotion) snap<T>() else tween<T>(STATE_FADE_MS, easing = FastOutSlowInEasing)
}

@Composable
fun rememberReduceMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        runCatching {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1.0f,
            ) == 0f
        }.getOrDefault(false)
    }
}
