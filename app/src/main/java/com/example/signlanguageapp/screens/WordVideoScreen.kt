package com.example.signlanguageapp.screens

import android.net.Uri
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavController
import com.example.signlanguageapp.ui.theme.Beige
import com.example.signlanguageapp.ui.theme.Navy
import com.example.signlanguageapp.ui.theme.SkyBlue
import com.example.signlanguageapp.ui.theme.Teal

@Composable
fun WordVideoScreen(
    navController: NavController,
    title: String,
    videoRes: Int
) {

    val context = LocalContext.current

    val exoPlayer = remember {

        ExoPlayer.Builder(context).build().apply {

            val videoUri = Uri.parse(
                "android.resource://${context.packageName}/$videoRes"
            )

            val mediaItem = MediaItem.fromUri(videoUri)

            setMediaItem(mediaItem)

            prepare()

            playWhenReady = true

            // MUTE VIDEO
            volume = 0f
        }
    }

    DisposableEffect(Unit) {

        onDispose {
            exoPlayer.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SkyBlue)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = title,
            color = Navy,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(24.dp)
        ) {

            AndroidView(

                factory = {

                    PlayerView(context).apply {

                        player = exoPlayer

                        layoutParams =
                            android.view.ViewGroup.LayoutParams(
                                MATCH_PARENT,
                                MATCH_PARENT
                            )

                        // OPTIONAL:
                        // hides volume button UI
                        useController = true
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .background(Beige)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Teal
            )
        ) {

            Text(
                text = "Back",
                color = Color.White
            )
        }
    }
}