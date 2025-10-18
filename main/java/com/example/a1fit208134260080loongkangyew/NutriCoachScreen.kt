package com.example.a1fit208134260080loongkangyew

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a1fit208134260080loongkangyew.data.GenAI.GenAIViewModel
import com.example.a1fit208134260080loongkangyew.data.GenAI.UiState

@Composable
fun NutriCoachScreenFun(navController: NavController, genAIViewModel: GenAIViewModel){
    val uiState by genAIViewModel.uiState.collectAsState()
    val allTips by genAIViewModel.allTips.collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    val fruitUiState by genAIViewModel.fruitData.collectAsState()
    var fruitNameInput by remember { mutableStateOf("") }

    Scaffold (
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    "NutriCoach",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = fruitNameInput,
                        onValueChange = { fruitNameInput = it },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(50),
                        singleLine = true,
                        label = { Text("Fruit Name") }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
                            if (fruitNameInput.isNotBlank()) {
                                genAIViewModel.getFruitByName(fruitNameInput.trim())
                            }
                        },
                        shape = RoundedCornerShape(50)
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color.White
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("Details", color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                ) {
                    val infoList = listOf(
                        "family" to fruitUiState.family,
                        "calories" to fruitUiState.calories.toString(),
                        "fat" to fruitUiState.fat.toString(),
                        "sugar" to fruitUiState.sugar.toString(),
                        "carbohydrates" to fruitUiState.carbohydrates.toString(),
                        "protein" to fruitUiState.protein.toString()
                    )

                    infoList.forEach { (label, value) ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    label,
                                    fontSize = 14.sp,
                                    modifier = Modifier.weight(0.35f)
                                )

                                Text(
                                    ":",
                                    fontSize = 14.sp,
                                    modifier = Modifier.weight(0.1f)
                                )

                                Text(
                                    value,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp,
                                    modifier = Modifier.weight(0.55f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                }

                HorizontalDivider(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    genAIViewModel.sendPrompt("Generate a short encouraging message to help someone improve their fruit intake.")
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text(
                    text = "Motivational Message (AI)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
            when (uiState) {
                is UiState.Success -> {
                    Column {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = (uiState as UiState.Success).outputText,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                is UiState.Error -> {
                    Text(
                        text = "Error: ${(uiState as UiState.Error).errorMessage}",
                        color = Color.Red
                    )
                }

                else -> {}
            }

            Spacer(modifier = Modifier.height(6.dp))

            Button(
                onClick = { showDialog = true },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Shows All Tips")
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    confirmButton = {
                        Button(
                            onClick = { showDialog = false }
                        ) {
                            Text("Close")
                        }
                    },
                    title = { Text("All Motivational Tips") },
                    text = {
                        if (allTips.isEmpty()) {
                            Text("There is no motivational tips saved previously")
                        } else {
                            Column {
                                allTips.forEach { tip ->
                                    Text(tip.message)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    }
                                }
                            }
                        }
                    )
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