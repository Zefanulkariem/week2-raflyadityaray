package com.raflyadityaray.week2raflyadityaray

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raflyadityaray.week2raflyadityaray.ui.theme.Week2raflyadityarayTheme
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle

val GoogleSans = FontFamily(
    Font(R.font.googlesans),
    Font(R.font.googlesans_italic, FontWeight.Normal, FontStyle.Italic)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week2raflyadityarayTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IdentifyPage()
                }
            }
        }
    }
}

@Composable
fun IdentifyPage() {
    var uriHandler = LocalUriHandler.current

    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(start = 0.dp, 100.dp, 0.dp, 20.dp)
    ) {
        Image(
            painterResource(R.drawable.foto_profil),
            contentDescription = "Foto Profil",
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(50.dp))
        )
        Text(
            text = "Rafly Aditya Ray",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = GoogleSans
           // modifier = Modifier.padding(start = )
        )
        Text(
            text = "103022530017",
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = GoogleSans
        )
        Text(
            text = "S1 Rekayasa Perangkat Lunak",
            modifier = Modifier.padding(start = 0.dp, 0.dp, 0.dp, 20.dp),
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = GoogleSans
        )
        Text(
            text = "Mahasiswa RPL hobi yang ngulik berbau DKV (motion / design graphics," +
                    " dan bikin animasi 3D). Suka eksperimen visual yang rapi.",
            textAlign = TextAlign.Center,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = GoogleSans
        )
        Image(
            painterResource(R.drawable.post),
            contentDescription = "Post",
            modifier = Modifier.size(350.dp)
        )

        Button(
            onClick = {
                uriHandler.openUri("https://linktr.ee/raflyadityaray")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF238699), // Background tombol (Tailwind indigo-600)
            )
        ) {
            Icon(Icons.Default.Favorite,
                contentDescription = null,
                modifier = Modifier.padding(0.dp, 0.dp, 10.dp, 0.dp))
            Text("Mampir ke Linktree ku yuk!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IdentifyPreview() {
    IdentifyPage()
}