package edu.iesam.loginreddit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import edu.iesam.loginreddit.ui.LoginParent
import edu.iesam.loginreddit.ui.theme.LoginRedditTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginRedditTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginParent(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
