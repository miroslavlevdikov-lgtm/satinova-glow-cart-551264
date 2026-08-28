package satinova.cosmetics.satinovaglowcart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import satinova.cosmetics.satinovaglowcart.ui.composable.approot.AppRoot
import satinova.cosmetics.satinovaglowcart.ui.theme.YMIEKAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YMIEKAppTheme {
                AppRoot()
            }
        }
    }
}
