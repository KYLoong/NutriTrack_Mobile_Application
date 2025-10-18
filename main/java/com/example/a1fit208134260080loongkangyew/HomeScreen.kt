package com.example.a1fit208134260080loongkangyew

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a1fit208134260080loongkangyew.data.AuthManager
import com.example.a1fit208134260080loongkangyew.data.patient.PatientsViewModel

@Composable
fun HomeScreenFun(navController: NavController, patientsViewModel: PatientsViewModel){
    val patientId = AuthManager.getPatientId()?.toInt()
    val patient by patientsViewModel.patient.collectAsState()

    LaunchedEffect(patientId) {
        if (patientId != null) {
            patientsViewModel.fetchPatientById(patientId)
        }
    }

    Scaffold (
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top
            ){
                Text(
                    "Hello,",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 16.dp)
                )
                Text(
                    text = AuthManager.getPatientId().toString(),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp)
                )

                Row(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                ){
                    Text(
                        "You've already filled in your Food Intake Questionnaire, but you can change details here:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )

                    Button(
                        onClick = { navController.navigate("foodIntakeQuestionnaire") } ,
                        modifier = Modifier
                            .height(36.dp)
                    ) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Edit"
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text("Edit")
                    }
                }

                Image(
                    painter = painterResource(id = R.drawable.food_image),
                    contentDescription = "Food Plate",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .padding(16.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "My Score",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold)

                    Text(
                        "See all scores >",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.clickable{ navController.navigate("insight") }
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Row() {
                        Icon(
                            Icons.Default.KeyboardArrowUp,
                            contentDescription = "Arrow Upward"
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            "Your Food Quality score",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Text(
                        text = patient?.totalScore.toString(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Green
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    "What is the Food Quality Score?",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Your Food Quality Score provides a snapshot of your eating pattern align with established food guidelines, helping you identity both strengths and opportunities for improvement in your diet\n\n" +
                            "This personalized measurement considers various food groups including vegetables, fruits, whole grains, and proteins to give you practical insight for making healthier food choice.",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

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
                    selected = true,
                    onClick = { navController.navigate("home")}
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
                    selected = false,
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
                    onClick = { navController.navigate("settings")}
                )
            }
        }
    )
}
