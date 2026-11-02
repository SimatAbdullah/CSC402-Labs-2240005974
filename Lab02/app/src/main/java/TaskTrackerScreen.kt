package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class TeamTask(
    val id: Int,
    val title: String,
    val owner: String,
    val isDone: Boolean = false
)

@Composable
fun TaskTrackerScreen() {

    val tasks = remember {
        mutableStateListOf(
            TeamTask(1, "Task 1", "Sara", true),
            TeamTask(2, "Task 2", "Ali", true),
            TeamTask(3, "Task 3", "Nora"),
            TeamTask(4, "Task 4", "Omar")
        )
    }

    val done = tasks.count { it.isDone }
    val open = tasks.count { !it.isDone }
    val total = tasks.size

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0B2545))
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SummaryItem("$done", "Done")
            SummaryItem("$open", "Open")
            SummaryItem("$total", "Total")
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tasks) { task ->

                TaskRow(
                    task = task,
                    onToggle = {
                        val index = tasks.indexOf(task)

                        tasks[index] = task.copy(
                            isDone = !task.isDone
                        )
                    }
                )
            }
        }

        Button(
            onClick = {
                tasks.add(
                    TeamTask(
                        id = (tasks.maxOfOrNull { it.id } ?: 0) + 1,
                        title = "New task",
                        owner = "Simat"
                    )
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Add task")
        }
    }
}

@Composable
fun SummaryItem(value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            color = Color.White
        )
    }
}

@Composable
fun TaskRow(
    task: TeamTask,
    onToggle: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = task.isDone,
                onCheckedChange = {
                    onToggle()
                }
            )

            Column {
                Text(
                    text = task.title,
                    fontWeight = FontWeight.Bold,
                    color = if (task.isDone) Color.Gray else Color.Black,
                    textDecoration =
                        if (task.isDone)
                            TextDecoration.LineThrough
                        else
                            TextDecoration.None
                )

                Text(
                    text = task.owner,
                    color = Color.Gray
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskTrackerScreenPreview() {
    TaskTrackerScreen()
}