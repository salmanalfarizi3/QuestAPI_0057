
package com.example.prak11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.prak11.ui.theme.Prak11Theme
import com.example.prak11.uicontroller.PetaNavigasi

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Prak11Theme {
                PetaNavigasi()
            }
        }
    }
}
