package com.example.signlanguageapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.signlanguageapp.data.*
import com.example.signlanguageapp.ui.theme.Beige
import com.example.signlanguageapp.ui.theme.Navy
import com.example.signlanguageapp.ui.theme.SkyBlue
import com.example.signlanguageapp.ui.theme.Teal

@Composable
fun WordListScreen(
    navController: NavController,
    groupName: String,
    language: String
) {

    val words = when (groupName) {

        "Actions" -> actionWords

        "Basic" -> basicWords

        "Emergency" -> emergencyWords

        "Family" -> familyWords

        "Feelings" -> feelingWords

        "Greetings" -> greetingWords

        "Questions" -> questionWords

        else -> emptyList()
    }

    val kannadaWords = mapOf(

        "Drink" to "ಕುಡಿಯು",
        "Eat" to "ತಿನ್ನು",
        "Fast" to "ವೇಗ",
        "Finished" to "ಮುಗಿದಿದೆ",
        "Go" to "ಹೋಗು",
        "Jump" to "ಜಿಗಿ",
        "Play" to "ಆಟ",
        "Read" to "ಓದು",
        "Run" to "ಓಡು",
        "Sleep" to "ನಿದ್ರೆ",
        "Slow" to "ನಿಧಾನ",
        "Small" to "ಸಣ್ಣ",
        "Stand" to "ನಿಲ್ಲು",
        "Stop" to "ನಿಲ್ಲಿಸು",
        "Talk" to "ಮಾತನಾಡು",
        "Work" to "ಕೆಲಸ",
        "Write" to "ಬರೆ",

        "Bad" to "ಕೆಟ್ಟದು",
        "Big" to "ದೊಡ್ಡದು",
        "Close" to "ಮುಚ್ಚು",
        "Come" to "ಬಾ",
        "Good" to "ಒಳ್ಳೆಯದು",
        "Home" to "ಮನೆ",
        "Me" to "ನಾನು",
        "No" to "ಇಲ್ಲ",
        "Open" to "ತೆರೆ",
        "Remember" to "ನೆನಪಿಡು",
        "Yes" to "ಹೌದು",

        "Deaf" to "ಕಿವುಡ",
        "Emergency" to "ತುರ್ತು",
        "Help" to "ಸಹಾಯ",
        "Hospital" to "ಆಸ್ಪತ್ರೆ",

        "Aunt" to "ಅತ್ತೆ",
        "Baby" to "ಮಗು",
        "Brother" to "ಅಣ್ಣ",
        "Daughter" to "ಮಗಳು",
        "Father" to "ತಂದೆ",
        "Grandfather" to "ತಾತ",
        "Grandmother" to "ಅಜ್ಜಿ",
        "Mother" to "ತಾಯಿ",
        "Son" to "ಮಗ",
        "Uncle" to "ಮಾಮ",

        "Confused" to "ಗೊಂದಲ",
        "Dont Understand" to "ಅರ್ಥವಾಗಲಿಲ್ಲ",
        "Excited" to "ಉತ್ಸಾಹ",
        "Hungry" to "ಹಸಿವು",
        "Sad" to "ದುಃಖ",
        "Sick" to "ಅನಾರೋಗ್ಯ",
        "Thirsty" to "ದಾಹ",
        "Tired" to "ದಣಿವು",
        "Understand" to "ಅರ್ಥ",
        "Upset" to "ಬೇಸರ",

        "Excuse Me" to "ಕ್ಷಮಿಸಿ",
        "Hello" to "ನಮಸ್ಕಾರ",
        "Please" to "ದಯವಿಟ್ಟು",
        "Sorry" to "ಕ್ಷಮಿಸಿ",
        "Thank You" to "ಧನ್ಯವಾದ",
        "Welcome" to "ಸ್ವಾಗತ",

        "How" to "ಹೇಗೆ",
        "What" to "ಏನು",
        "Where" to "ಎಲ್ಲಿ",
        "Which" to "ಯಾವುದು",
        "Who" to "ಯಾರು"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SkyBlue)
            .padding(20.dp)
    ) {

        Text(
            text =
                if (language == "kannada")
                    kannadaWords[groupName] ?: groupName
                else
                    groupName,

            color = Navy,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text =
                if (language == "kannada")
                    "ಒಂದು ಪದವನ್ನು ಆಯ್ಕೆಮಾಡಿ"
                else
                    "Choose a word",

            color = Teal,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            items(words) { word ->

                val displayWord =
                    if (language == "kannada")
                        kannadaWords[word.word] ?: word.word
                    else
                        word.word

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            navController.navigate(
                                "word_video/$displayWord/${word.videoRes}"
                            )
                        },

                    shape = RoundedCornerShape(22.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Beige
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 5.dp
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = displayWord,
                            color = Navy,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}