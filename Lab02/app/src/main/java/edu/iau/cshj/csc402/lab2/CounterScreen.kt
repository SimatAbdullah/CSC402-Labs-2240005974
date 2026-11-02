package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AttendanceCounter() {

    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "STUDENTS PRESENT",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card {
            Text(
                text = "$count",
                fontSize = 52.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(
                    horizontal = 50.dp,
                    vertical = 20.dp
                )
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row {

            Button(
                onClick = {
                    if (count > 0) {
                        count--
                    }
                },
                enabled = count > 0
            ) {
                Text("−")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    count++
                }
            ) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                count = 0
            },
            enabled = count > 0
        ) {
            Text("Reset")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (count == 0) {
                "Tap + to check a student in."
            } else {
                "$count of 30 students checked in."
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AttendanceCounterPreview() {
    AttendanceCounter()
}

