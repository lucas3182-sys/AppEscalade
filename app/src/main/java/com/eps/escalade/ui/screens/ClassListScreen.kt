package com.eps.escalade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eps.escalade.data.ClassGroup
import com.eps.escalade.data.StudentEntity
import com.eps.escalade.ui.components.AppTopBar
import com.eps.escalade.ui.theme.Chalk
import com.eps.escalade.ui.theme.StoneDark
import com.eps.escalade.ui.theme.StoneMid

@Composable
fun ClassListScreen(
    title: String,
    students: List<StudentEntity>,
    onBack: () -> Unit,
    onPick: (String) -> Unit
) {
    Column(Modifier.fillMaxSize().background(Chalk)) {
        AppTopBar(
            title = title,
            onBack = onBack,
            showLogo = false,
            iconColor = Color.Black
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(ClassGroup.ALL) { className ->
                val isOther = className.startsWith("Autres")
                val count = students.count { it.className == className }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (isOther) StoneMid else StoneDark)
                        .clickable { onPick(className) }
                        .padding(vertical = 20.dp, horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        className,
                        color = Chalk,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (isOther) 15.sp else 20.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "$count élève${if (count > 1) "s" else ""}",
                        color = Chalk.copy(alpha = 0.6f),
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}
