package com.example.a1fit208134260080loongkangyew

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a1fit208134260080loongkangyew.data.AuthManager
import com.example.a1fit208134260080loongkangyew.data.patient.PatientsViewModel

@Composable
fun SettingsScreenFun(
    navController: NavController,
    patientsViewModel: PatientsViewModel
) {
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
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    Text(
                        text = "Settings",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = "ACCOUNT",
                        color = Color.Gray,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    SettingItem(Icons.Default.Person, patient?.name.toString())
                    SettingItem(Icons.Default.Phone, patient?.phoneNumber.toString())
                    SettingItem(Icons.Default.AccountBox, patient?.patientId.toString())

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(modifier = Modifier.height(16.dp))
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "OTHER SETTINGS",
                        color = Color.Gray,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OtherSettingItem(
                        Icons.Default.ExitToApp,
                        "Logout",
                        onClick = {
                            AuthManager.logout(context)
                            navController.navigate("login")
                        }
                    )

                    OtherSettingItem(
                        Icons.Default.Person,
                        "Clinician Login",
                        onClick = {
                            navController.navigate("clinicianLogin")
                        }
                    )
                }
            }
        },
        bottomBar = {
            BottomAppBar {
                NavigationBarItem(
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Home", modifier = Modifier.size(20.dp))
                    },
                    label = { Text("Home") },
                    selected = false,
                    onClick = { navController.navigate("home") }
                )
                NavigationBarItem(
                    icon = {
                        Icon(painter = painterResource(R.drawable.insight_icon), contentDescription = "Insight", modifier = Modifier.size(20.dp))
                    },
                    label = { Text("Insight") },
                    selected = false,
                    onClick = {
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(painter = painterResource(R.drawable.nutricoach_icon), contentDescription = "NutriCoach", modifier = Modifier.size(20.dp))
                    },
                    label = { Text("NutriCoach") },
                    selected = false,
                    onClick = { navController.navigate("nutricoach") }
                )
                NavigationBarItem(
                    icon = {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", modifier = Modifier.size(20.dp))
                    },
                    label = { Text("Settings") },
                    selected = true,
                    onClick = { navController.navigate("settings") }
                )
            }
        }
    )
}


@Composable
fun SettingItem(icon: ImageVector, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = label,
            fontSize = 16.sp
        )
    }
}

@Composable
fun OtherSettingItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp)
            .clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = label,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.Default.KeyboardArrowRight,
            contentDescription = "Go To",
            modifier = Modifier.size(20.dp)
        )
    }
}