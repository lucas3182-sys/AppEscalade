package com.eps.escalade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.eps.escalade.data.ClassGroup
import com.eps.escalade.data.StudentEntity
import com.eps.escalade.ui.components.AppTopBar
import com.eps.escalade.ui.theme.Chalk
import com.eps.escalade.ui.theme.ChalkMuted
import com.eps.escalade.ui.theme.StoneDark

@Composable
fun ModificationScreen(
    className: String,
    students: List<StudentEntity>,
    onBack: () -> Unit,
    onAdd: (String) -> Unit,
    onRename: (StudentEntity, String) -> Unit,
    onDelete: (Long) -> Unit
) {
    var newName by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<Long?>(null) }
    var editValue by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(Chalk)) {
        AppTopBar(
            title = "Modifications — ${ClassGroup.displayName(className)}",
            onBack = onBack,
            showLogo = false,
            iconColor = Color.Black
        )

        if (students.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("Aucun élève pour l'instant.", color = StoneDark.copy(alpha = 0.6f))
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(students, key = { it.id }) { student ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(alpha = 0.5f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (editingId == student.id) {
                            OutlinedTextField(
                                value = editValue,
                                onValueChange = { editValue = it },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                            Button(onClick = {
                                if (editValue.isNotBlank()) onRename(student, editValue)
                                editingId = null
                            }) { Text("OK") }
                        } else {
                            Text(
                                student.name,
                                modifier = Modifier.weight(1f),
                                fontWeight = FontWeight.Bold,
                                color = StoneDark
                            )
                            OutlinedButton(onClick = {
                                editingId = student.id
                                editValue = student.name
                            }) { Text("Modifier") }
                        }

                        IconButton(
                            onClick = { onDelete(student.id) },
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFD64545))
                        ) {
                            Icon(Icons.Filled.Close, contentDescription = "Supprimer", tint = Color.White)
                        }
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(StoneDark)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Prénom du nouvel élève") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = ChalkMuted,
                        unfocusedContainerColor = Chalk
                    )
                )
                Button(onClick = {
                    if (newName.isNotBlank()) {
                        onAdd(newName)
                        newName = ""
                    }
                }) { Text("Ajouter") }
            }

            // Bouton retour redondant : toujours visible, même clavier tactile ouvert.
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("← RETOUR À LA LISTE DES CLASSES")
            }
        }
    }
}
