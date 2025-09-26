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
// Using 'mutableIntStateOf' is more efficient for integer states than 'mutableStateOf<Int>'.
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
// 'rememberSaveable' is crucial for preserving state across configuration changes, like screen rotation.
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

// MainActivity is the entry point of the app, responsible for setting up the initial UI.
class MainActivity : ComponentActivity() {
    // The onCreate method is called when the activity is first created.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent defines the UI using Jetpack Compose functions.
        setContent {
            // AssignmentTwoQ3Theme applies the custom theme to the entire app.
            AssignmentTwoQ3Theme {
                // Surface is a container that provides a background color.
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // This composable contains the main logic and UI for the screen.
                    KotlinPracticeScreen()
                }
            }
        }
    }
}

/**
 * A composable function that demonstrates several Kotlin and Jetpack Compose concepts:
 * 1. State management with `rememberSaveable` for text input.
 * 2. A `when` expression to determine output based on input.
 * 3. Handling of nullable types with a `let` block.
 * 4. A simple counter with increment and reset logic.
 */
@Composable
fun KotlinPracticeScreen() {
    // 'rememberSaveable' holds the state for the animal input field. It starts with "cat".
    var animal by rememberSaveable { mutableStateOf("cat") }
    // Holds the state for the corresponding animal sound.
    var sound by rememberSaveable { mutableStateOf("") }

    // This function encapsulates the logic for finding an animal's sound.
    fun findSound(animal: String): String {
        // A 'when' expression is a concise way to handle multiple conditions, like a switch statement.
        // 'trim()' and 'lowercase()' make the check case-insensitive and ignore whitespace.
        return when (animal.trim().lowercase()) {
            "cat" -> "meow"
            "dog" -> "woof"
            "fish" -> "fishfishfish"
            "goose" -> "quack"
            else -> "invalid animal" // Provides a default case for unknown animals.
        }
    }

    // This line is a side-effect. Every time the composable re-renders (e.g., when 'animal' changes),
    // it recalculates the sound.
    sound = findSound(animal)

    // A nullable String state to demonstrate safe calls and null checks.
    var message: String? by rememberSaveable { mutableStateOf("The string is nullable") }
    // An integer state for the counter, initialized to 0.
    var counter by rememberSaveable { mutableIntStateOf(0) }

    // The main layout container, a Column arranges its children vertically.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(60.dp), // Adds padding around the entire column.
        horizontalAlignment = Alignment.CenterHorizontally, // Centers all children horizontally.
        verticalArrangement = Arrangement.spacedBy(16.dp) // Adds 16.dp of space between each child.
    ) {
        // Part 1: Animal sound finder UI.
        Text("Part 1: Animal Sounds", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = animal, // The text field displays the current 'animal' state.
            onValueChange = { newValue ->
                animal = newValue // Updates the state when the user types.
            },
            label = { Text("Enter animal (cat, dog, fish, goose)") },
            singleLine = true, // Restricts the input to a single line.
            modifier = Modifier.fillMaxWidth() // Makes the text field span the full width.
        )
        Text("Sound: $sound") // Displays the calculated sound.

        Spacer(Modifier.height(16.dp)) // Explicitly adds vertical space.

        // Part 2: Demonstrates handling nullable types.
        Text("Part 2: Nullable Message", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        // 'let' is a scope function that executes a block of code only if the object is not null.
        message?.let { nonNullMessage ->
            Text("Message is: $nonNullMessage")
        } ?: Text("Message is null.") // The elvis operator (?:) provides a fallback UI if 'message' is null.

        Spacer(Modifier.height(16.dp))

        // Part 3: A counter with buttons to increment and reset.
        Text("Part 3: Counter (Max count 5)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Current count: $counter") // Displays the current value of the counter.

        // A Row arranges its children horizontally.
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center, // Centers the buttons in the row.
            verticalAlignment = Alignment.CenterVertically
        ) {
            // The "Increase" button.
            Button(
                onClick = {
                    // The counter will only increment if it's less than 5.
                    if (counter < 5) {
                        counter++
                    }
                },
                // Custom colors for the button.
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3DDC84),
                    contentColor = Color.Black
                )
            ) {
                Text("Increase")
            }

            Spacer(Modifier.width(16.dp)) // Adds horizontal space between the buttons.

            // The "Reset" button.
            Button(
                onClick = {
                    counter = 0 // Resets the counter state to 0.
                },
                // Uses colors from the app's Material theme.
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
            ) {
                Text("Reset")
            }
        }

        // This conditional block displays an error message only when the counter reaches its maximum.
        if (counter >= 5) {
            Text(
                "Counter cannot exceed 5.",
                color = MaterialTheme.colorScheme.error, // Uses the theme's designated error color.
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
