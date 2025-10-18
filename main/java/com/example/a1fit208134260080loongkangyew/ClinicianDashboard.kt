package com.example.a1fit208134260080loongkangyew

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a1fit208134260080loongkangyew.data.GenAI.GenAIViewModel
import com.example.a1fit208134260080loongkangyew.data.GenAI.UiState
import com.example.a1fit208134260080loongkangyew.data.patient.PatientsViewModel

@Composable
fun ClinicianDashboardFun(navController: NavController, patientsViewModel: PatientsViewModel, genAIViewModel: GenAIViewModel) {
    val allPatients by patientsViewModel.allPatient.collectAsState(initial = emptyList())
    val uiState by genAIViewModel.uiState.collectAsState()

    val (maleAvg, femaleAvg) = remember(allPatients) {
        val males = allPatients.filter { it.sex.lowercase() == "male" }
        val females = allPatients.filter { it.sex.lowercase() == "female" }

        val maleAvg = if (males.isNotEmpty()) males.map { it.totalScore }.average() else 0.0
        val femaleAvg = if (females.isNotEmpty()) females.map { it.totalScore }.average() else 0.0

        Pair(maleAvg, femaleAvg)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Clinician Dashboard",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        listOf(
            "Average HEIFA (Male)" to maleAvg,
            "Average HEIFA (Female)" to femaleAvg
        ).forEach { (label, value) ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(label, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(":", fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("%.1f".format(value))
                }
            }
        }

        Button(
            onClick = {
                genAIViewModel.analyzePatientData(allPatients)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text(
                "Find Data Pattern",
                fontWeight = FontWeight.Bold
            )
        }

        when (uiState) {
            is UiState.Success -> {
                Text(
                    "The 3 Patterns from the dataset:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 150.dp, max = 550.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(12.dp)
                ) {
                    Text(
                        text = (uiState as UiState.Success).outputText,
                        fontSize = 14.sp
                    )
                }
            }

            is UiState.Error -> {
                Text(
                    text = "Error: ${(uiState as UiState.Error).errorMessage}",
                    color = Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            else -> {}
        }

        Button(
            onClick = { navController.navigate("settings") },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Done")
        }
    }
}