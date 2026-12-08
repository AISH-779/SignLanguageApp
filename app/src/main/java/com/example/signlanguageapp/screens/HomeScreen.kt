package com.example.signlanguageapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.signlanguageapp.data.*

@Composable
fun HomeScreen(navController: NavController) {

    val language = LanguageState.currentLanguage.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔹 TOGGLE BUTTON
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(onClick = {
                LanguageState.currentLanguage.value =
                    if (language == Language.ENGLISH)
                        Language.KANNADA
                    else
                        Language.ENGLISH
            }) {
                Text(if (language == Language.ENGLISH) "Kannada" else "English")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 🔹 TITLE
        Text(
            text = Strings.title(language),
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = Strings.subtitle(language),
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 🔹 START LEARNING CARD
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(Color(0xFF3A8DFF), Color(0xFF6DD5FA))
                    ),
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(16.dp)
        ) {

            Column {
                Text(
                    text = "Start Learning",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = {}) {
                    Text(Strings.startLesson(language))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Learn")

        Spacer(modifier = Modifier.height(10.dp))

        // 🔹 GRID (ALPHABETS + NUMBERS)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Alphabets
            Card(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
                    .clickable {
                        navController.navigate("alphabet_grid")
                    },
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(Strings.alphabets(language))
                }
            }

            // Numbers
            Card(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
                    .clickable {
                        navController.navigate("numbers_grid")
                    },
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(Strings.numbers(language))
                }
            }
        }
    }
}