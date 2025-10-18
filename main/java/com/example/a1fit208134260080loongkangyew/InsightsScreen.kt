package com.example.a1fit208134260080loongkangyew

import android.content.Context
import android.content.Intent
import android.content.Intent.ACTION_SEND
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a1fit208134260080loongkangyew.data.AuthManager
import com.example.a1fit208134260080loongkangyew.data.patient.PatientsViewModel
import java.io.BufferedReader
import java.io.InputStreamReader

@Composable
fun InsightsScreenFun(navController: NavController, patientsViewModel: PatientsViewModel){
    val context = LocalContext.current
    val patientId = AuthManager.getPatientId()?.toInt()
    val patient by patientsViewModel.patient.collectAsState()

    LaunchedEffect(patientId) {
        if (patientId != null) {
            patientsViewModel.fetchPatientById(patientId)
        }
    }

    Scaffold(
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Insights: Food Score",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                ){
                    SliderRow("Vegetables", remember { mutableStateOf(patient?.vegetablesScore ?: 0f) })
                    SliderRow("Fruits", remember { mutableStateOf(patient?.fruitsScore ?: 0f) })
                    SliderRow("Grains & Cereals", remember { mutableStateOf(patient?.grainsCerealsScore ?: 0f) })
                    SliderRow("Whole Grains", remember { mutableStateOf(patient?.wholeGrainsScore ?: 0f) })
                    SliderRow("Meat & Alternatives", remember { mutableStateOf(patient?.meatAlternativesScore ?: 0f) })
                    SliderRow("Dairy", remember { mutableStateOf(patient?.dairyScore ?: 0f) })
                    SliderRow("Water", remember { mutableStateOf(patient?.waterScore ?: 0f) })
                    SliderRow("Unsaturated Fats", remember { mutableStateOf(patient?.unsaturatedFatsScore ?: 0f) })
                    SliderRow("Saturated Fats", remember { mutableStateOf(patient?.saturatedFatsScore ?: 0f) })
                    SliderRow("Sodium", remember { mutableStateOf(patient?.sodiumScore ?: 0f) })
                    SliderRow("Sugar", remember { mutableStateOf(patient?.sugarScore ?: 0f) })
                    SliderRow("Alcohol", remember { mutableStateOf(patient?.alcoholScore ?: 0f) })
                    SliderRow("Discretionary Foods", remember { mutableStateOf(patient?.discretionaryFoodsScore ?: 0f) })
                }

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    "Total Food Quality Score",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Slider(
                        value = patient?.totalScore ?: 0f,
                        onValueChange = {},
                        valueRange = 0f..100f,
                        steps = 5,
                        enabled = false,
                        colors = SliderDefaults.colors(
                            disabledActiveTickColor = Color.White,
                            disabledThumbColor = Color.Blue,
                            disabledActiveTrackColor = Color.Blue,
                            disabledInactiveTrackColor = Color.LightGray
                        ),
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .weight(1.2f),
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        "${patient?.totalScore}/100",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(0.4f)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val shareIntent = Intent(ACTION_SEND)
                        shareIntent.type = "text/plain"
                        shareIntent.putExtra(Intent.EXTRA_TEXT, "I got a HEIFA score of ${patient?.totalScore}! How about you?")
                        context.startActivity(Intent.createChooser(shareIntent, "Share text via"))
                    } ,
                    modifier = Modifier
                        .height(40.dp)
                        .width(230.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.share_icon),
                        contentDescription = "Share with someone"
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text("Share with someone")
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = { navController.navigate("nutricoach") } ,
                    modifier = Modifier
                        .height(40.dp)
                        .width(200.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.rocket_icon),
                        contentDescription = "Improve my diet!"
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text("Improve my diet!")
                }


            }
        },
        bottomBar = {
            BottomAppBar {
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home",
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    label = { Text("Home")},
                    selected = false,
                    onClick = { navController.navigate("home") }
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.insight_icon),
                            contentDescription = "Insight",
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    label = { Text("Insight")},
                    selected = true,
                    onClick = { navController.navigate("insight") }
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.nutricoach_icon),
                            contentDescription = "Nutricoach",
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    label = { Text("Nutricoach")},
                    selected = false,
                    onClick = { navController.navigate("nutricoach") }
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "Settings",
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    label = { Text("Settings")},
                    selected = false,
                    onClick = { navController.navigate("settings") }
                )
            }
        }
    )
}

@Composable
fun SliderRow(food: String, score: MutableState<Float>){
    val foodScoreOf5= listOf("Grains & Cereals", "Whole Grains", "Water", "Alcohol", "Unsaturated Fats", "Saturated Fats")
    val maxScore = if (food in foodScoreOf5) 5 else 10

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            food,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
            )

        Slider(
            value = score.value,
            onValueChange = {score.value = it},
            valueRange = 0f..10f,
            steps = 5,
            enabled = false,
            colors = SliderDefaults.colors(
                disabledActiveTickColor = Color.White,
                disabledThumbColor = Color.Blue,
                disabledActiveTrackColor = Color.Blue,
                disabledInactiveTrackColor = Color.LightGray
            ),
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .height(30.dp)
                .weight(1.2f)
        )

        Text(
            "${score.value}/${maxScore}",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(0.35f)
        )
    }
}


