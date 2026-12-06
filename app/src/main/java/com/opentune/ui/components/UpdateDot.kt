package com.opentune.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Kept for callers that still compose the former update indicator. */
@Composable
fun updatePending(): Boolean = false

/** The small status dot; no updater state or download flow is attached. */
@Composable
fun UpdateDot(modifier: Modifier = Modifier, size: Dp = 9.dp) {
    Box(
        modifier
            .size(size)
            .border(1.5.dp, MaterialTheme.colorScheme.background, CircleShape)
            .background(Color(0xFFFF453A), CircleShape),
    )
}

/** Compatibility wrapper; update indicators remain hidden after updater removal. */
@Composable
fun WithUpdateDot(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(modifier) {
        content()
        AnimatedVisibility(false, Modifier.align(Alignment.TopEnd), enter = scaleIn(), exit = scaleOut()) {
            UpdateDot(size = 12.dp)
        }
    }
}
