
package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// UI State
data class PlannerUiState(
    val greeting: String = "Welcome, Simat!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

// Stateless Home Screen
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = uiState.greeting)

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} done"
        )

        Button(
            onClick = onCompleteTask,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Complete a Task")
        }

        uiState.tasks.forEach { task ->
            Button(
                onClick = { onTaskClick(task) }
            ) {
                Text(task)
            }
        }
    }
}

// Route owns the state
@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit
) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Welcome, Simat!",
                totalTasks = 3,
                completedTasks = 0,
                tasks = listOf(
                    "Lab 5 Report",
                    "Study for Database Exam",
                    "Complete Android Assignment"
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onCompleteTask = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        },
        onTaskClick = onTaskClick
    )
}

// Preview 1: Nothing Done
@Preview(
    showBackground = true,
    name = "Nothing Done"
)
@Composable
private fun PlannerPreviewOne() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Welcome, Simat!",
                totalTasks = 3,
                completedTasks = 0,
                tasks = listOf(
                    "Lab 5 Report",
                    "Study for Database Exam",
                    "Complete Android Assignment"
                )
            ),
            onCompleteTask = {},
            onTaskClick = {}
        )
    }
}

// Preview 2: Everything Done
@Preview(
    showBackground = true,
    name = "Everything Done"
)
@Composable
private fun PlannerPreviewTwo() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Welcome, Simat!",
                totalTasks = 3,
                completedTasks = 3,
                tasks = listOf(
                    "Lab 5 Report",
                    "Study for Database Exam",
                    "Complete Android Assignment"
                )
            ),
            onCompleteTask = {},
            onTaskClick = {}
        )
    }
}
