package com.example.a1fit208134260080loongkangyew

import android.app.TimePickerDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a1fit208134260080loongkangyew.data.AuthManager
import com.example.a1fit208134260080loongkangyew.data.foodintake.FoodIntake
import com.example.a1fit208134260080loongkangyew.data.foodintake.FoodIntakeViewModel
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodIntakeQuestionnaireFun(navController: NavController, foodIntakeViewModel: FoodIntakeViewModel){
    val context = LocalContext.current
    val patientId = AuthManager.getPatientId()?.toInt()
    val foodIntake by foodIntakeViewModel.foodIntake.collectAsState()

    LaunchedEffect(patientId) {
        if (patientId != null) {
            foodIntakeViewModel.getFoodIntakeById(patientId)
        }
    }

    val personas = listOf(
        "Health Devotee", "Mindful Eater", "Wellness Striver",
        "Balance Seeker", "Health Procrastinator", "Food Carefree"
    )
    val mealTime = remember(foodIntake) { mutableStateOf(foodIntake?.mealTime ?: "12:00") }
    val sleepTime = remember(foodIntake) { mutableStateOf(foodIntake?.sleepTime ?: "20:00") }
    val wakeTime = remember(foodIntake) { mutableStateOf(foodIntake?.wakeTime ?: "08:00") }
    val mealTimePickerDialog = TimePickerFun(mealTime)
    val sleepTimePickerDialog = TimePickerFun(sleepTime)
    val wakeTimePickerDialog = TimePickerFun(wakeTime)

    var fruits by remember(foodIntake) { mutableStateOf(foodIntake?.fruits ?: false) }
    var vegetables by remember(foodIntake) { mutableStateOf(foodIntake?.vegetables ?: false) }
    var grains by remember(foodIntake) { mutableStateOf(foodIntake?.grains ?: false) }
    var redMeat by remember(foodIntake) { mutableStateOf(foodIntake?.redMeat ?: false) }
    var seafood by remember(foodIntake) { mutableStateOf(foodIntake?.seafood ?: false) }
    var poultry by remember(foodIntake) { mutableStateOf(foodIntake?.poultry ?: false)}
    var fish by remember(foodIntake) { mutableStateOf(foodIntake?.fish ?: false) }
    var eggs by remember(foodIntake) { mutableStateOf(foodIntake?.eggs ?: false) }
    var nutsSeeds by remember(foodIntake) { mutableStateOf(foodIntake?.nutsSeeds ?: false) }
    var isExpanded by remember(foodIntake) { mutableStateOf(false) }
    var selectedPersona by remember(foodIntake) { mutableStateOf(foodIntake?.selectedOption ?: "Select Option") }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Food Intake Questionnaire")},
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate("login")
                    }
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    "Tick all the food categories you can eat",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = fruits, onCheckedChange = {
                            fruits = it
                        })
                        Text("Fruits", modifier = Modifier.padding(end = 33.dp))

                        Checkbox(checked = vegetables, onCheckedChange = {
                            vegetables = it
                        })
                        Text("Vegetables", modifier = Modifier.padding(end = 4.dp))

                        Checkbox(checked = grains, onCheckedChange = {
                            grains = it
                        })
                        Text("Grains")
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = redMeat, onCheckedChange = {
                            redMeat = it
                        })
                        Text("Red Meat", modifier = Modifier.padding(end = 10.dp))

                        Checkbox(checked = seafood, onCheckedChange = {
                            seafood = it
                        })
                        Text("Seafood", modifier = Modifier.padding(end = 21.dp))

                        Checkbox(checked = poultry, onCheckedChange = {
                            poultry = it
                        })
                        Text("Poultry")
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = fish, onCheckedChange = {
                            fish = it
                        })
                        Text("Fish", modifier = Modifier.padding(end = 41.dp))

                        Checkbox(checked = eggs, onCheckedChange = {
                            eggs = it
                        })
                        Text("Eggs", modifier = Modifier.padding(end = 43.dp))

                        Checkbox(checked = nutsSeeds, onCheckedChange = {
                            nutsSeeds = it
                        })
                        Text("Nuts / Seeds")
                    }
                }


                Text(
                    "Your Persona",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    "People can be broadly classified into 6 different types based on\n" +
                            "their eating preference. Click on each button below to find out\n" +
                            "the different types, and select the type that best fits you!",
                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(4.dp))
                
                PersonaButton()

                Spacer(modifier = Modifier.height(10.dp))


                Text(
                    "Which persona best fits you?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )

                ExposedDropdownMenuBox(
                    expanded = isExpanded,
                    onExpandedChange = { isExpanded = !isExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedPersona,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = isExpanded,
                        onDismissRequest = { isExpanded = false }
                    ) {
                        personas.forEach { persona ->
                            DropdownMenuItem(
                                text = { Text(persona) },
                                onClick = {
                                    selectedPersona = persona
                                    isExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Timings",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )


                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "What time of day approx. do you normally eat your biggest meal?",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )


                        OutlinedTextField(
                            value = mealTime.value,
                            onValueChange = {},
                            modifier = Modifier
                                .width(120.dp)
                                .height(55.dp)
                                .clickable { mealTimePickerDialog.show() },
                            readOnly = true,
                            label = { Text("Meal Time", fontSize = 14.sp) },
                            leadingIcon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.clock_icon),
                                    contentDescription = "Pick Time",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "What time of day approx. do you go to sleep at night?",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )

                        OutlinedTextField(
                            value = sleepTime.value,
                            onValueChange = {},
                            modifier = Modifier
                                .width(120.dp)
                                .height(55.dp)
                                .clickable { sleepTimePickerDialog.show() },
                            readOnly = true,
                            label = { Text("Sleep Time", fontSize = 14.sp) },
                            leadingIcon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.clock_icon),
                                    contentDescription = "Pick Time",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "What time of day approx. do you wake up in the morning?",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )

                        OutlinedTextField(
                            value = wakeTime.value,
                            onValueChange = {},
                            modifier = Modifier
                                .width(120.dp)
                                .height(55.dp)
                                .clickable { wakeTimePickerDialog.show() },
                            readOnly = true,
                            label = { Text("Wake Time", fontSize = 14.sp) },
                            leadingIcon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.clock_icon),
                                    contentDescription = "Pick Time",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )
                    }
                }

                SaveButtonFun(
                    fruits = fruits,
                    vegetables = vegetables,
                    grains = grains,
                    redMeat = redMeat,
                    seafood = seafood,
                    poultry = poultry,
                    fish = fish,
                    eggs = eggs,
                    nutsSeeds = nutsSeeds,
                    selectedPersona = selectedPersona,
                    mealTime = mealTime.value,
                    sleepTime = sleepTime.value,
                    wakeTime = wakeTime.value,
                    navController = navController,
                    foodIntakeViewModel = foodIntakeViewModel
                )

            }
        }
    )
}

@Composable
fun PersonaButton() {
    var selectedPersona by remember { mutableStateOf<Triple<String, String, Int>?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row {
            Button(
                onClick = { selectedPersona = Triple("Health Devotee",
                    "I’m passionate about healthy eating & health plays a big part in my life. I use social media to follow active lifestyle personalities or get new recipes/exercise ideas. I may even buy superfoods or follow a particular type of diet. I like to think I am super healthy.",
                    R.drawable.persona_1) },
                modifier = Modifier
                    .padding(start = 8.dp, end = 14.dp),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(6.dp)
            ) {
                Text("Health Devotee")
            }

            Button(
                onClick = { selectedPersona = Triple("Mindful Eater",
                    "I’m health-conscious and being healthy and eating healthy is important to me. Although health means different things to different people, I make conscious lifestyle decisions about eating based on what I believe healthy means. I look for new recipes and healthy eating information on social media.",
                    R.drawable.persona_2) },
                modifier = Modifier
                    .padding(start = 18.dp, end = 14.dp),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(6.dp)
            ) {
                Text("Mindful Eater")
            }

            Button(
                onClick = { selectedPersona = Triple("Wellness Striver",
                    "I aspire to be healthy (but struggle sometimes). Healthy eating is hard work! I’ve tried to improve my diet, but always find things that make it difficult to stick with the changes. Sometimes I notice recipe ideas or healthy eating hacks, and if it seems easy enough, I’ll give it a go.",
                    R.drawable.persona_3) },
                modifier = Modifier
                    .padding(start = 22.dp, end = 8.dp),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(6.dp)
            ) {
                Text("Wellness Striver")
            }
        }

        Row {
            Button(
                onClick = { selectedPersona = Triple("Balance Seeker",
                    "I try and live a balanced lifestyle, and I think that all foods are okay in moderation. I shouldn’t have to feel guilty about eating a piece of cake now and again. I get all sorts of inspiration from social media like finding out about new restaurants, fun recipes and sometimes healthy eating tips.",
                    R.drawable.persona_4) },
                modifier = Modifier
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(6.dp)
            ) {
                Text("Balance Seeker")
            }

            Button(
                onClick = { selectedPersona = Triple("Health Procrastinator",
                    "I’m contemplating healthy eating but it’s not a priority for me right now. I know the basics about what it means to be healthy, but it doesn’t seem relevant to me right now. I have taken a few steps to be healthier but I am not motivated to make it a high priority because I have too many other things going on in my life.",
                    R.drawable.persona_5) },
                modifier = Modifier
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(6.dp)
            ) {
                Text("Health Procrastinator")
            }

            Button(
                onClick = { selectedPersona = Triple("Food Carefree",
                    "I’m not bothered about healthy eating. I don’t really see the point and I don’t think about it. I don’t really notice healthy eating tips or recipes and I don’t care what I eat.",
                    R.drawable.persona_6) },
                modifier = Modifier
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(6.dp)
            ) {
                Text("Food Carefree")
            }
        }

        selectedPersona?.let { (name, description, image) ->
            PersonaDialog(
                name = name,
                description = description,
                image = image,
                onDismiss = { selectedPersona = null }
            )
        }
    }
}

@Composable
fun PersonaDialog(name: String, description: String, image: Int, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = image),
                    contentDescription = name,
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        },
        text = {
            Text(description)
        },
        confirmButton = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(onClick = onDismiss) {
                    Text("Dismiss")
                }
            }
        }
    )
}

@Composable
fun TimePickerFun(mTime: MutableState<String>): TimePickerDialog{
    val mCalender = Calendar.getInstance()
    val mHour = mCalender.get(Calendar.HOUR_OF_DAY)
    val mMinute = mCalender.get(Calendar.MINUTE)

    mCalender.time = Calendar.getInstance().time
    return TimePickerDialog(
        LocalContext.current,
        {
            _, mHour: Int, mMinute: Int ->
            mTime.value = "$mHour:$mMinute"
        }, mHour, mMinute, false
    )
}


@Composable
fun SaveButtonFun(
    fruits: Boolean,
    vegetables: Boolean,
    grains: Boolean,
    redMeat: Boolean,
    seafood: Boolean,
    poultry: Boolean,
    fish: Boolean,
    eggs: Boolean,
    nutsSeeds: Boolean,
    selectedPersona: String,
    mealTime: String,
    sleepTime: String,
    wakeTime: String,
    navController: NavController,
    foodIntakeViewModel: FoodIntakeViewModel
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                val finalPersona = if (selectedPersona == "Select Option") "Health Devotee" else selectedPersona
                val patientId = AuthManager.getPatientId()?.toInt()
                if (patientId != null) {
                    val foodIntake = FoodIntake(
                        foodIntakeId = patientId,
                        patientId = patientId,
                        fruits = fruits,
                        vegetables = vegetables,
                        grains = grains,
                        redMeat = redMeat,
                        seafood = seafood,
                        poultry = poultry,
                        fish = fish,
                        eggs = eggs,
                        nutsSeeds = nutsSeeds,
                        selectedOption = finalPersona,
                        mealTime = mealTime,
                        sleepTime = sleepTime,
                        wakeTime = wakeTime
                    )
                    foodIntakeViewModel.insertFoodIntake(foodIntake)
                }
                navController.navigate("home")
            },
            modifier = Modifier
                .padding(start = 4.dp, end = 4.dp, bottom = 8.dp)
                .height(38.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.save_icon),
                    contentDescription = "Save"
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(text = "Save", fontSize = 16.sp)
            }
        }
    }
}