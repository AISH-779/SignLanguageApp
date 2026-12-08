package com.example.signlanguageapp.screens

import android.net.Uri
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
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
fun VideoPlayerScreen(
    navController: NavController,
    videoResId: Int
) {

    val context = LocalContext.current

    val exoPlayer = remember {

        ExoPlayer.Builder(context).build().apply {

            val videoUri = Uri.parse(
                "android.resource://${context.packageName}/$videoResId"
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
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Video Tutorial",
            color = Navy,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Learn sign language visually",
            color = Teal,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            shape = RoundedCornerShape(32.dp),

            colors = CardDefaults.cardColors(
                containerColor = Beige
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            AndroidView(
                factory = {

                    PlayerView(context).apply {

                        player = exoPlayer

                        useController = true

                        layoutParams =
                            android.view.ViewGroup.LayoutParams(
                                MATCH_PARENT,
                                MATCH_PARENT
                            )
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .clip(RoundedCornerShape(32.dp))
            )
        }
    }
}