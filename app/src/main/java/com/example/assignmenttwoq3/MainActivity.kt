package com.example.assignmenttwoq3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assignmenttwoq3.ui.theme.AssignmentTwoQ3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AssignmentTwoQ3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    KotlinPracticeScreen()
                }
            }
        }
    }
}

@Composable
fun KotlinPracticeScreen() {
    var animal by rememberSaveable { mutableStateOf("cat") }
    var sound by rememberSaveable { mutableStateOf("") }

    // Function used to find sound according to the animal inputted
    fun findSound(animal: String): String {
        return when (animal.trim().lowercase()) {
            "cat" -> "meow"
            "dog" -> "woof"
            "fish" -> "fishfishfish"
            "goose" -> "quack"
            else -> "invalid animal"
        }
    }

    sound = findSound(animal)

    var message: String? by rememberSaveable { mutableStateOf("The string is nullable") }
    var counter by rememberSaveable { mutableIntStateOf(0) }

    // Contains all parts
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(60.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Part 1
        Text("Part 1: Animal Sounds", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = animal,
            onValueChange = { newValue ->
                animal = newValue
            },
            label = { Text("Enter animal (cat, dog, fish, goose)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text("Sound: $sound")

        Spacer(Modifier.height(16.dp))

        // Part 2
        Text("Part 2: Nullable Message", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        message?.let { message ->
            Text("Message is: $message")
        } ?: Text("Message is null.")

        Spacer(Modifier.height(16.dp))

        // Part 3
        Text("Part 3: Counter (Max count 5)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Current count: $counter")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    if (counter < 5) {
                        counter++
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3DDC84),
                    contentColor = Color.Black
                )
            ) {
                Text("Increase")
            }

            Spacer(Modifier.width(16.dp))

            Button(
                onClick = {
                    counter = 0
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
            ) {
                Text("Reset")
            }
        }

        if (counter >= 5) {
            Text(
                "Counter cannot exceed 5.",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}