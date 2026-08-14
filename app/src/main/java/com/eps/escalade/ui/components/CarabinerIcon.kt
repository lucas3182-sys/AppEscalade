package com.eps.escalade.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Logo de l'application : silhouette d'un mousqueton d'escalade,
 * dessiné en vectoriel (pas de bitmap) pour rester net à toutes les tailles.
 */
@Composable
fun CarabinerIcon(modifier: Modifier = Modifier, size: Dp = 28.dp, color: Color = Color(0xFFE8631A)) {
    Canvas(modifier = modifier.size(size)) {
        val strokeWidth = this.size.minDimension * 0.09f
        val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round)
        val w = this.size.width
        val h = this.size.height
        val radius = w * 0.32f
        val center = Offset(w * 0.48f, h * 0.55f)

        drawArc(
            color = color,
            startAngle = -50f,
            sweepAngle = 300f,
            useCenter = false,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2),
            style = stroke
        )
        // porte (gate) du mousqueton
        drawLine(
            color = color,
            start = Offset(center.x + radius * 0.55f, center.y - radius * 0.85f),
            end = Offset(center.x + radius * 1.15f, center.y - radius * 1.35f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
    }
}
