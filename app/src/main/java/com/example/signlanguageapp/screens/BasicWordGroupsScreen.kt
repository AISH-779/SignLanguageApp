package com.example.signlanguageapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.example.signlanguageapp.data.basicWordGroups
import com.example.signlanguageapp.ui.theme.Beige
import com.example.signlanguageapp.ui.theme.Navy
import com.example.signlanguageapp.ui.theme.SkyBlue
import com.example.signlanguageapp.ui.theme.Teal

@Composable
fun BasicWordGroupsScreen(
    navController: NavController,
    language: String
) {

    val groupTitles = if (language == "kannada") {

        mapOf(
            "Actions" to "ಕ್ರಿಯೆಗಳು",
            "Basic" to "ಮೂಲ ಪದಗಳು",
            "Emergency" to "ತುರ್ತು ಪರಿಸ್ಥಿತಿ",
            "Family" to "ಕುಟುಂಬ",
            "Feelings" to "ಭಾವನೆಗಳು",
            "Greetings" to "ಶುಭಾಶಯಗಳು",
            "Questions" to "ಪ್ರಶ್ನೆಗಳು"
        )

    } else {

        emptyMap()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SkyBlue)
            .padding(20.dp)
    ) {

        Text(
            text =
                if (language == "kannada")
                    "ಮೂಲ ಪದಗಳ ವಿಭಾಗಗಳು"
                else
                    "Basic Word Groups",

            color = Navy,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text =
                if (language == "kannada")
                    "ಒಂದು ವಿಭಾಗವನ್ನು ಆಯ್ಕೆಮಾಡಿ"
                else
                    "Choose a category",

            color = Teal,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),

            verticalArrangement = Arrangement.spacedBy(16.dp),

            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(basicWordGroups) { group ->

                val displayTitle =
                    groupTitles[group.title] ?: group.title

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clickable {

                            navController.navigate(
                                "word_list/${group.title}/$language"
                            )
                        },

                    shape = RoundedCornerShape(24.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Beige
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )
                ) {

                    Box(
                        modifier = Modifier.fillMaxSize(),

                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = displayTitle,
                            color = Navy,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}