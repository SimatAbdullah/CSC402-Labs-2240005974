
package edu.iau.cshj.csc402.lab05courses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import edu.iau.cshj.csc402.lab05courses.navigation.CourseApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CourseApp()
            }
        }
    }
}
