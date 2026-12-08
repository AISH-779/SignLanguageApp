package com.example.signlanguageapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun EnglishHomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SkyBlue)
            .padding(24.dp)
    ) {

        Text(
            text = "English Sign Language",
            color = Navy,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Choose a category",
            color = Teal,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        // ALPHABETS CARD

        HomeCard(
            title = "Alphabets",
            subtitle = "Learn A to Z hand signs",
            bottomText = "A - Z",
            onClick = {
                navController.navigate("alphabet_grid")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // NUMBERS CARD

        HomeCard(
            title = "Numbers",
            subtitle = "Learn number hand signs",
            bottomText = "0 - 9",
            onClick = {
                navController.navigate("numbers_grid")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // BASIC WORDS CARD

        HomeCard(
            title = "Basic Words",
            subtitle = "Learn daily sign language words",
            bottomText = "Greetings • Family • Actions",
            onClick = {
                navController.navigate("basic_word_groups/english")
            }
        )
    }
}

@Composable
fun HomeCard(
    title: String,
    subtitle: String,
    bottomText: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = Beige
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = title,
                color = Navy,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = subtitle,
                color = Teal,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = bottomText,
                color = Navy,
                fontSize = 20.sp
            )
        }
    }
}