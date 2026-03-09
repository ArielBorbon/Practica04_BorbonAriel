package borbon.ariel.navigationcontrol_borbonariel_252116.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun LoginScreen(onClick:() -> Unit){
    Column (
        modifier = Modifier.fillMaxSize()
    ) {
        Text(text = "Pantalla Login")
        Button(onClick = {  onClick()  }
        )
        {
            Text(text = "Ingresar al listado")
        }
    }
}


@Preview (showBackground = true)
@Composable
fun LoginScreenPreview(){
    LoginScreen()
}
