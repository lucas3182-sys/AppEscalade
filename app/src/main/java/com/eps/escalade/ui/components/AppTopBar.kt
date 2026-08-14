package com.eps.escalade.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.eps.escalade.ui.theme.Chalk
import com.eps.escalade.ui.theme.StoneDark

@Composable
fun AppTopBar(
    title: String,
    onBack: (() -> Unit)?,
    showLogo: Boolean = true,
    iconColor: Color = Chalk
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(StoneDark)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (onBack != null) {
            Row(
                modifier = Modifier
                    .height(44.dp)
                    .clip(CircleShape)
                    .background(Chalk.copy(alpha = 0.12f))
                    .clickable { onBack() }
                    .padding(start = 10.dp, end = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = iconColor)
                Text("RETOUR", color = iconColor, style = MaterialTheme.typography.labelLarge)
            }
        }
        if (showLogo) {
            CarabinerIcon(size = 20.dp)
        }
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.titleMedium,
            color = Chalk,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
    }
}
