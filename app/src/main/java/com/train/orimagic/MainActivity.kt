package com.train.orimagic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.train.orimagic.ui.theme.OrimagicTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContent {
            OrimagicTheme {
                LandingScreen() //Pourquoi ladingscreen doit etre a l'intetieur de orimagictheme?

            }
        }
    }
}

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val fontName = GoogleFont("Almendra")

val customFontFamily = FontFamily(
    Font(googleFont = fontName, fontProvider = provider)
)


@Composable
fun LandingScreen() {

    val infiniteTransition = rememberInfiniteTransition(label = "brume")

    // Animation infinie : offsetY va de 0 à 1 et boucle
    val offsetY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 12000,  // Durée du cycle : 12 secondes pour un mouvement lent
                easing = LinearEasing     // Mouvement constant (pas d'accélération)
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "brume offset"
    )


    // 1. Le conteneur principal (La pile)
    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.craig5), contentDescription = "craig poster description", modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop // Pour que l'image remplisse bien l'écran
        )

        // 2. Effet brume : gradient sombre qui monte
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { translationY = offsetY * size.height }  // Déplace vers le haut
        ) {
            // Gradient : transparent en haut → noir semi-transparent en bas
            Box(
                modifier = Modifier     // au debut l'animation devrait commencer sombre  et s'eclairclir avec le temps mais au debut ca commence clair et donc quand ca s'elcalirci soudainement ca produit une sensation bizare
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,               // Haut : invisible
                                Color.Black.copy(alpha = 0.4f),  // Milieu : brume légère
                                Color.Black.copy(alpha = 0.7f)   // Bas : plus sombre
                            ),
                            startY = 0f,
                            endY = Float.POSITIVE_INFINITY   // Étire bien
                        )
                    )
            )
        }


        /*// Texte temporaire pour tester visibilité et style
        Text(
            text = "Active l’Artefact !",
            modifier = Modifier
                .align(Alignment.Center)
                .padding(16.dp),
            color = Color.White,// visible sur fond sombre
            style = MaterialTheme.typography.headlineLarge
        )*/

        // 3. Les éléments par-dessus (alignés au centre)
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 150.dp),
            verticalArrangement = Arrangement.Center, // Centre verticalement
            horizontalAlignment = Alignment.CenterHorizontally, // Centre horizontalement
        ) {
            // Ici on mettra le Logo
            Text(text = "CRAIG",
                color = Color.White,
                fontFamily = customFontFamily,
                style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(15.dp)) // Pour créer un espace


            Button(onClick = { /* Plus tard : naviguer vers l'écran 2 */ }) {
                Text("Activer l'Artefact")
            }
        }

    }
}



@Preview(
    showBackground = true,
    showSystemUi = true, // Affiche la barre d'état et de navigation du téléphone
    name = "Aperçu de l'Écran d'Accueil"
)
@Composable
fun LandingScreenPreview() {
    // Il est important d'envelopper ton aperçu dans le thème de ton application
    OrimagicTheme {
        LandingScreen()
    }
}
