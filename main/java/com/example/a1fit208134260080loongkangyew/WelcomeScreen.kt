package com.example.a1fit208134260080loongkangyew

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a1fit208134260080loongkangyew.data.AuthManager
import com.example.a1fit208134260080loongkangyew.data.GenAI.GenAIViewModel
import com.example.a1fit208134260080loongkangyew.data.foodintake.FoodIntakeViewModel
import com.example.a1fit208134260080loongkangyew.data.patient.PatientsViewModel

class WelcomeScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        AuthManager.loadUserId(this)
        setContent {
            val patientsViewModel: PatientsViewModel = ViewModelProvider(
                this, PatientsViewModel.PatientsViewModelFactory(this@WelcomeScreen)
            )[PatientsViewModel::class.java]

            val foodIntakeViewModel: FoodIntakeViewModel = ViewModelProvider(
                this, FoodIntakeViewModel.FoodIntakeViewModelFactory(this@WelcomeScreen)
            )[FoodIntakeViewModel::class.java]

            val genAIViewModel = ViewModelProvider(
                this, GenAIViewModel.GenAIViewModelFactory(this@WelcomeScreen)
            )[GenAIViewModel::class.java]

            val navController = rememberNavController()
            val userId by AuthManager.userId

            var startDestination by remember { mutableStateOf("") }
            if (userId!= null) {
                startDestination = "foodIntakeQuestionnaire"
            } else {
                startDestination = "welcome"
            }

            NavHostSection(
                navController = navController,
                patientsViewModel = patientsViewModel,
                foodIntakeViewModel = foodIntakeViewModel,
                genAIViewModel = genAIViewModel,
                startDestination = startDestination
            )
        }
    }
}


@Composable
fun WelcomeScreenFun(navController: NavHostController) {

    Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "NutriTrack",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.nutritracklogo),
            contentDescription = "NutriTrack",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(16.dp)
        )

        Text(
            text = "This app provides general health and nutrition information \n " +
                    "for educational purposes only. It is not intended as \n" +
                    "medical advice, diagnosis, or treatment. Always consult a \n" +
                    "qualified healthcare professional before making any\n" +
                    " changes to your diet, exercise, or health regimen.\n " +
                    "Use this app at your own risk.\n " +
                    "If you’d like to an Accredited Practicing Dietitian (APD),\n" +
                    "please visit the Monash Nutrition/Dietetics Clinic \n" +
                    "(discounted rates for students): \n " +
                    "https://www.monash.edu/medicine/scs/nutrition/clinics/nutrition",
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(27.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("login") },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = "Login", fontSize = 18.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "Designed by Loong Kang Yew (34260080)",
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun NavHostSection(
    navController: NavHostController,
    patientsViewModel: PatientsViewModel,
    foodIntakeViewModel: FoodIntakeViewModel,
    genAIViewModel: GenAIViewModel,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier.fillMaxSize()
    ) {
        composable("welcome") {
            WelcomeScreenFun(
                navController = navController,
            )
        }
        composable("login") {
            LoginScreenFun(
                navController = navController,
                patientsViewModel = patientsViewModel
            )
        }
        composable("register") {
            RegisterScreenFun(
                navController = navController,
                patientsViewModel = patientsViewModel
            )
        }
        composable("foodIntakeQuestionnaire") {
            FoodIntakeQuestionnaireFun(
                navController = navController,
                foodIntakeViewModel = foodIntakeViewModel
            )
        }
        composable("home") {
            HomeScreenFun(
                navController = navController,
                patientsViewModel = patientsViewModel
            )
        }
        composable("insight") {
            InsightsScreenFun(
                navController = navController,
                patientsViewModel = patientsViewModel
            )
        }
        composable("nutricoach") {
            NutriCoachScreenFun(
                navController = navController,
                genAIViewModel = genAIViewModel
            )
        }
        composable("settings") {
            SettingsScreenFun(
                navController = navController,
                patientsViewModel = patientsViewModel
            )
        }
        composable("clinicianLogin") {
            ClinicianLoginScreenFun(
                navController = navController
            )
        }
        composable("clinicianDashboard") {
            ClinicianDashboardFun(
                navController = navController,
                patientsViewModel = patientsViewModel,
                genAIViewModel = genAIViewModel
            )
        }
    }
}



