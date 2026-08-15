package com.eps.escalade.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eps.escalade.R
import com.eps.escalade.ui.components.AppTopBar
import com.eps.escalade.ui.theme.Chalk
import com.eps.escalade.ui.theme.RopeTeal
import com.eps.escalade.ui.theme.RopeTealDark
import com.eps.escalade.ui.theme.CarabinerOrange
import com.eps.escalade.ui.theme.CarabinerOrangeDark

@Composable
fun MenuScreen(onBack: () -> Unit, onValidations: () -> Unit, onModifications: () -> Unit) {
    // Image plein écran (même taille que l'écran d'accueil) ; la barre du
    // haut est posée par-dessus en overlay, elle ne réduit donc pas la zone
    // visible de l'image.
    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_home),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)))

        AppTopBar(
            title = "Menu principal",
            onBack = onBack,
            showLogo = false,
            iconColor = Color.Black
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MenuCard(
                title = "Validations sécuritaires",
                subtitle = "Évaluer les élèves",
                gradient = Brush.linearGradient(listOf(CarabinerOrange, CarabinerOrangeDark)),
                onClick = onValidations
            )
            Spacer(Modifier.height(14.dp))
            MenuCard(
                title = "Modifications",
                subtitle = "Gérer les listes d'élèves",
                gradient = Brush.linearGradient(listOf(RopeTeal, RopeTealDark)),
                onClick = onModifications
            )
        }
    }
}

@Composable
private fun MenuCard(
    title: String,
    subtitle: String,
    gradient: Brush,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.75f)
            .clip(RoundedCornerShape(16.dp))
            .background(gradient)
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        Text(title.uppercase(), color = Chalk, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
        Spacer(Modifier.height(2.dp))
        Text(subtitle, color = Chalk.copy(alpha = 0.85f), fontSize = 12.sp)
    }
}
