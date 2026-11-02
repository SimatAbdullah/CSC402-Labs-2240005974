package edu.iau.cshj.csc402.csc402lab3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier
) {

    val students = listOf(
        Student(
            name = "Simat Ahmed",
            program = "Computer Science",
            gpa = "4.42",
            email = "simat@iau.edu.sa",
            city = "Jubail"
        ),
        Student(
            name = "Sara Ali",
            program = "Computer Science",
            gpa = "4.70",
            email = "sara@iau.edu.sa",
            city = "Dammam"
        ),
        Student(
            name = "Nora Mohammed",
            program = "Information Systems",
            gpa = "4.55",
            email = "nora@iau.edu.sa",
            city = "Khobar"
        ),
        Student(
            name = "Layan Khalid",
            program = "Computer Science",
            gpa = "4.30",
            email = "layan@iau.edu.sa",
            city = "Qatif"
        ),
        Student(
            name = "Reem Abdullah",
            program = "Cybersecurity",
            gpa = "4.65",
            email = "reem@iau.edu.sa",
            city = "Dammam"
        )
    )

    Scaffold(
        modifier = modifier,

        topBar = {
            TopAppBar(
                title = {
                    Text("My Profile")
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit profile"
                )
            }
        }

    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {


            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Students")
                    Text("${students.size} students")
                }
            }


            items(students) { student ->
                StudentCard(
                    student = student
                )
            }
        }
    }
}