package com.example.signlanguageapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.signlanguageapp.ui.theme.Beige
import com.example.signlanguageapp.ui.theme.Navy
import com.example.signlanguageapp.ui.theme.SkyBlue
import com.example.signlanguageapp.ui.theme.Teal

@Composable
fun KannadaHomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SkyBlue)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "ಕನ್ನಡ ಸಂಜ್ಞಾ ಭಾಷೆ",
            color = Navy,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "ಒಂದು ವಿಭಾಗವನ್ನು ಆಯ್ಕೆಮಾಡಿ",
            color = Teal,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ವ್ಯಂಜನಗಳು

        KannadaHomeCard(
            title = "ವ್ಯಂಜನಗಳು",
            subtitle = "ಕನ್ನಡ ವ್ಯಂಜನಗಳನ್ನು ಕಲಿಯಿರಿ",
            bottomText = "ಕ ಖ ಗ ಘ ಙ",
            onClick = {
                navController.navigate("vyanjanagalu")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ಸ್ವರಗಳು

        KannadaHomeCard(
            title = "ಸ್ವರಗಳು",
            subtitle = "ಸ್ವರಗಳ ವಿಡಿಯೋ ಪಾಠಗಳು",
            bottomText = "ಅ ಆ ಇ ಈ",
            onClick = {
                navController.navigate("swaragalu")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ಸಂಖ್ಯೆಗಳು

        KannadaHomeCard(
            title = "ಸಂಖ್ಯೆಗಳು",
            subtitle = "೦ ರಿಂದ ೯ ರವರೆಗೆ ಕಲಿಯಿರಿ",
            bottomText = "೦ - ೯",
            onClick = {
                navController.navigate("kannada_numbers")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ಮೂಲ ಪದಗಳು

        KannadaHomeCard(
            title = "ಮೂಲ ಪದಗಳು",
            subtitle = "ದೈನಂದಿನ ಬಳಕೆಯ ಸಂಜ್ಞಾ ಪದಗಳನ್ನು ಕಲಿಯಿರಿ",
            bottomText = "ಶುಭಾಶಯ • ಕುಟುಂಬ • ಕ್ರಿಯೆಗಳು",
            onClick = {
                navController.navigate("basic_word_groups/kannada")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun KannadaHomeCard(
    title: String,
    subtitle: String,
    bottomText: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(24.dp),

        colors = CardDefaults.cardColors(
            containerColor = Beige
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),

            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = title,
                color = Navy,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                color = Teal,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = bottomText,
                color = Navy,
                fontSize = 18.sp
            )
        }
    }
}