package borbon.ariel.navigationcontrol_borbonariel_252116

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
import borbon.ariel.navigationcontrol_borbonariel_252116.navigation.AppNavigation
import borbon.ariel.navigationcontrol_borbonariel_252116.ui.theme.NavigationControl_BorbonAriel_252116Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationControl_BorbonAriel_252116Theme {
                    AppNavigation()

                }
            }
        }
    }


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NavigationControl_BorbonAriel_252116Theme {
        Greeting("Android")
    }
}