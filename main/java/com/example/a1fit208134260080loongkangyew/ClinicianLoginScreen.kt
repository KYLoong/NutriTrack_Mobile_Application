package com.example.a1fit208134260080loongkangyew

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ClinicianLoginScreenFun(navController: NavController){
    var clinicianKey by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var clinicianKeyError by remember { mutableStateOf(false) }

    val key = "dollar-entry-apples"

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {


        Spacer(modifier = Modifier.height(50.dp))

        Text(
            "Clinician Login",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(horizontal = 12.dp)
        )

        OutlinedTextField(
            value = clinicianKey,
            onValueChange = { clinicianKey = it },
            label = { Text("Clinician Key") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(12.dp),
            isError = clinicianKeyError
        )

        if (errorMessage.isNotEmpty()) {
            Text(errorMessage, color = MaterialTheme.colorScheme.error)
        }
        
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (clinicianKey == "") {
                    clinicianKeyError = true
                    errorMessage = "Please fill in the Key"
                } else if (clinicianKey != key) {
                    clinicianKeyError = true
                    errorMessage = "Incorrect Clinician Key"
                } else {
                    navController.navigate("clinicianDashboard")
                }
            }
        ) {
            Text("Clinician Login")
        }
    }
}