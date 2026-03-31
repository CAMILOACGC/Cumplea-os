package com.example.cumpleaos

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cumpleaos.ui.theme.CumpleañosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CumpleañosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BirthdayGreetingWithMusicAndImage(
                        message = "¡Feliz Cumpleaños Zully!",
                        from = "Con todo mi cariño"
                    )
                }
            }
        }
    }
}

@Composable
fun BirthdayGreetingWithMusicAndImage(message: String, from: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    
    // Configuración de la música (asegúrate de que el archivo se llame feliz_cumpleanos.mp3)
    DisposableEffect(Unit) {
        val mediaPlayer = try {
            MediaPlayer.create(context, R.raw.feliz_cumpleanos).apply {
                isLooping = true
                start()
            }
        } catch (e: Exception) {
            null
        }

        onDispose {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.birthday_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            alpha = 0.7f
        )
        
        BirthdayGreetingText(
            message = message,
            from = from,
            modifier = Modifier.fillMaxSize().padding(16.dp)
        )
    }
}

@Composable
fun BirthdayGreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            text = message,
            fontSize = 70.sp,
            lineHeight = 80.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = from,
            fontSize = 28.sp,
            modifier = Modifier
                .padding(top = 24.dp)
                .align(alignment = Alignment.End),
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BirthdayCardPreview() {
    CumpleañosTheme {
        BirthdayGreetingText(
            message = "¡Feliz Cumpleaños Zully!",
            from = "De parte de tu mejor amigo"
        )
    }
}
