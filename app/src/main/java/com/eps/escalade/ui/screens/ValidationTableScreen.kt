package com.eps.escalade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eps.escalade.data.ClassGroup
import com.eps.escalade.data.EvalColor
import com.eps.escalade.data.Skill
import com.eps.escalade.data.StudentEntity
import com.eps.escalade.ui.components.AppTopBar
import com.eps.escalade.ui.theme.Chalk
import com.eps.escalade.ui.theme.StoneDark
import com.eps.escalade.ui.theme.StoneMid

data class CellRequest(val student: StudentEntity, val skill: Skill)

@Composable
fun ValidationTableScreen(
    className: String,
    students: List<StudentEntity>,
    colorFor: (studentId: Long, skill: Skill) -> EvalColor,
    onBack: () -> Unit,
    onSetEvaluation: (Long, Skill, EvalColor) -> Unit
) {
    var request by remember { mutableStateOf<CellRequest?>(null) }

    Column(Modifier.fillMaxSize().background(Chalk)) {
        AppTopBar(
            title = "Validations — ${ClassGroup.displayName(className)}",
            onBack = onBack,
            showLogo = false,
            iconColor = Color.Black
        )

        if (students.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(
                    "Aucun élève dans cette classe.\nAjoutez des élèves depuis Modifications.",
                    color = StoneMid,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Column(Modifier.weight(1f).horizontalScroll(rememberScrollState())) {
                // En-tête des colonnes
                Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                    Text("PRÉNOM", modifier = Modifier.width(140.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp, color = StoneMid)
                    Skill.ALL.forEach { skill ->
                        Text(
                            skill.label,
                            modifier = Modifier.width(90.dp),
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            lineHeight = 12.sp,
                            maxLines = 2,
                            color = StoneMid,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                LazyColumn(Modifier.fillMaxWidth()) {
                    items(students, key = { it.id }) { student ->
                        Row(
                            Modifier
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                student.name,
                                modifier = Modifier.width(140.dp),
                                fontWeight = FontWeight.Bold,
                                color = StoneDark
                            )
                            Skill.ALL.forEach { skill ->
                                val color = colorFor(student.id, skill)
                                Box(
                                    modifier = Modifier
                                        .width(90.dp)
                                        .padding(4.dp)
                                        .wrapContentWidth(Alignment.CenterHorizontally),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                            .background(color.background)
                                            .border(width = 2.dp, color = color.ring, shape = CircleShape)
                                            .clickable { request = CellRequest(student, skill) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (color == EvalColor.VERT) {
                                            Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Légende
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(StoneDark)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                EvalColor.ORDER.forEach { c ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(10.dp).clip(RoundedCornerShape(5.dp)).background(c.background))
                        Spacer(Modifier.width(4.dp))
                        Text(c.label, color = Chalk.copy(alpha = 0.7f), fontSize = 9.sp)
                    }
                }
            }
        }
    }

    request?.let { req ->
        ColorPickerDialog(
            studentName = req.student.name,
            skillLabel = req.skill.label,
            current = colorFor(req.student.id, req.skill),
            onChoose = { color ->
                onSetEvaluation(req.student.id, req.skill, color)
                request = null
            },
            onDismiss = { request = null }
        )
    }
}

@Composable
private fun ColorPickerDialog(
    studentName: String,
    skillLabel: String,
    current: EvalColor,
    onChoose: (EvalColor) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(studentName, fontWeight = FontWeight.ExtraBold) },
        text = {
            Column {
                Text(skillLabel, color = StoneMid, fontSize = 13.sp)
                Spacer(Modifier.height(12.dp))
                EvalColor.ORDER.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { color ->
                            val isActive = color == current
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(color.background)
                                    .border(width = 2.dp, color = color.ring, shape = RoundedCornerShape(12.dp))
                                    .clickable { onChoose(color) }
                                    .padding(vertical = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    color.label,
                                    fontSize = 11.sp,
                                    fontWeight = if (isActive) FontWeight.ExtraBold else FontWeight.Medium,
                                    color = if (color == EvalColor.ROUGE || color == EvalColor.VERT) Color.White else StoneDark,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Fermer") }
        }
    )
}
