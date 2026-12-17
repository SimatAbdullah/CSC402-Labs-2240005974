package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.StudyTask
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "Welcome, Simat!",
    val tasks: List<StudyTask> = emptyList()
) {
    val totalTasks: Int get() = tasks.size
    val completedTasks: Int get() = tasks.count { it.isDone }
}

private fun sampleTasks() = listOf(
    StudyTask(1, "Lab 5 Report", "CSC402"),
    StudyTask(2, "Study for Database Exam", "Databases"),
    StudyTask(3, "Complete Android Assignment", "CSC402"),
    StudyTask(4, "Review Kotlin", "CSC402"),
    StudyTask(5, "Prepare Presentation", "HCI")
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting)
        Text("${uiState.completedTasks} of ${uiState.totalTasks} done")

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int, String) -> Unit
) {
    var uiState by remember {
        mutableStateOf(PlannerUiState(tasks = sampleTasks()))
    }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = { id ->
            uiState.tasks.find { it.id == id }?.let { task ->
                onTaskClick(task.id, task.title)
            }
        },
        onDoneChange = { id, done ->
            uiState = uiState.copy(
                tasks = uiState.tasks.map {
                    if (it.id == id) it.copy(isDone = done) else it
                }
            )
        }
    )
}

@Preview(showBackground = true, name = "Task Not Done")
@Composable
private fun TaskNotDonePreview() {
    StudyPlannerTheme {
        TaskItem(
            task = StudyTask(1, "Lab Report", "CSC402"),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}

@Preview(showBackground = true, name = "Task Done")
@Composable
private fun TaskDonePreview() {
    StudyPlannerTheme {
        TaskItem(
            task = StudyTask(1, "Lab Report", "CSC402", true),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}

@Preview(showBackground = true, name = "Five Tasks")
@Composable
private fun FiveTasksPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(tasks = sampleTasks()),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}

