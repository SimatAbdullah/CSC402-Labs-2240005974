package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// CSC 402 Â· Lecture 6 application â€” Study Planner
// Lecture slides: "Step 2 Â· The Route connects the ViewModel"
//                 "Step 3 Â· The Screen draws the state"
// Naming (Lecture 4): StudyPlannerRoute OWNS the state, StudyPlannerScreen only DRAWS.

// â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€ The Route: owns the state â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€
@Composable
fun StudyPlannerRoute(viewModel: StudyPlannerViewModel = viewModel()) {

    // TODO 2 â€” Replace the placeholder line below with a draft text state that
    //          survives rotation: a var named draft, made with rememberSaveable,
    //          that starts as "".
    var draft by rememberSaveable { mutableStateOf("") }   // â† placeholder: delete this line when you do TODO 2

    StudyPlannerScreen(
        uiState = viewModel.uiState,            // state flows DOWN
        draft = draft,
        onDraftChange = {
            draft = it // TODO 3
        },
        onAddTask = {
            viewModel.addTask(draft)
            draft = "" // TODO 4
        }
    )
}

// â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€ The Screen: stateless â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€
@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        TaskCount(count = uiState.tasks.size)

        AddTaskRow(text = draft, onTextChange = onDraftChange, onAdd = onAddTask) // TODO 5
        //          text = draft, onTextChange = onDraftChange, onAdd = onAddTask

        // TODO 6 â€” Show every task in uiState.tasks as a Text("â€¢ $task")
        //          (hint: uiState.tasks.forEach { task -> â€¦ })
    }
}

// â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€ Preview: no app, no ViewModel needed â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€
@Preview(showBackground = true)
@Composable
fun StudyPlannerScreenPreview() {
    StudyPlannerScreen(
        uiState = StudyPlannerUiState(tasks = listOf("Read Ch. 2", "Finish Lab 6")),
        draft = "",
        onDraftChange = {},
        onAddTask = {}
    )
}




