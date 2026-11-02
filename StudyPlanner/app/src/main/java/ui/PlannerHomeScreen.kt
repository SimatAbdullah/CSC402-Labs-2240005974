

package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "Welcome, Simat!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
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
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Welcome, Simat!",
                totalTasks = 7,
                completedTasks = 3
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onCompleteTask = {
            uiState = uiState.copy(
                completedTasks = uiState.completedTasks + 1
            )
        }
    )
}

@Preview(showBackground = true, name = "Nothing Done")
@Composable
private fun PlannerPreviewOne() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 0),
            onCompleteTask = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything Done")
@Composable
private fun PlannerPreviewTwo() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 7),
            onCompleteTask = {}
        )
    }
}
