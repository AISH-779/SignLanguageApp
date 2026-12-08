package com.example.signlanguageapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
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
import com.example.signlanguageapp.data.englishNumbers
import com.example.signlanguageapp.ui.theme.Beige
import com.example.signlanguageapp.ui.theme.Navy
import com.example.signlanguageapp.ui.theme.SkyBlue
import com.example.signlanguageapp.ui.theme.Teal

@Composable
fun KannadaNumbersScreen(navController: NavController) {

    val kannadaTexts = listOf(
        "೦ - ಸೊನ್ನೆ",
        "೧ - ಒಂದು",
        "೨ - ಎರಡು",
        "೩ - ಮೂರು",
        "೪ - ನಾಲ್ಕು",
        "೫ - ಐದು",
        "೬ - ಆರು",
        "೭ - ಏಳು",
        "೮ - ಎಂಟು",
        "೯ - ಒಂಬತ್ತು"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SkyBlue)
            .padding(20.dp)
    ) {

        Text(
            text = "ಸಂಖ್ಯೆಗಳು",
            color = Navy,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "ಸಂಖ್ಯೆಗಳನ್ನು ಆಯ್ಕೆಮಾಡಿ",
            color = Teal,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),

            verticalArrangement = Arrangement.spacedBy(14.dp),

            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            itemsIndexed(englishNumbers) { index, item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clickable {

                            navController.navigate(
                                "kannada_number_detail/${kannadaTexts[index]}/${item.image}"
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
                            text = kannadaTexts[index].split(" - ")[0],
                            color = Navy,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}