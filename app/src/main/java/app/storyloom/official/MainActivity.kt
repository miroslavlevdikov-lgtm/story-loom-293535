package app.storyloom.official

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import app.storyloom.official.ui.composable.approot.AppRoot
import app.storyloom.official.ui.theme.ProductAppFTTZKTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductAppFTTZKTheme {
                AppRoot()
            }
        }
    }
}