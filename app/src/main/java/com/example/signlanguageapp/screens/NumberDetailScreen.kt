package com.example.signlanguageapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.signlanguageapp.ui.theme.Beige
import com.example.signlanguageapp.ui.theme.Navy
import com.example.signlanguageapp.ui.theme.SkyBlue
import com.example.signlanguageapp.ui.theme.Teal

@Composable
fun NumberDetailScreen(
    navController: NavController,
    number: String
) {

    val imageRes = when (number) {

        "0" -> com.example.signlanguageapp.R.drawable.n0
        "1" -> com.example.signlanguageapp.R.drawable.n1
        "2" -> com.example.signlanguageapp.R.drawable.n2
        "3" -> com.example.signlanguageapp.R.drawable.n3
        "4" -> com.example.signlanguageapp.R.drawable.n4
        "5" -> com.example.signlanguageapp.R.drawable.n5
        "6" -> com.example.signlanguageapp.R.drawable.n6
        "7" -> com.example.signlanguageapp.R.drawable.n7
        "8" -> com.example.signlanguageapp.R.drawable.n8
        "9" -> com.example.signlanguageapp.R.drawable.n9

        else -> com.example.signlanguageapp.R.drawable.n1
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
            text = "Number: $number",
            color = Navy,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = Beige
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            Image(
                painter = painterResource(id = imageRes),

                contentDescription = number,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .padding(20.dp),

                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Teal
            ),

            shape = RoundedCornerShape(18.dp)
        ) {

            Text(
                text = "Back",
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}