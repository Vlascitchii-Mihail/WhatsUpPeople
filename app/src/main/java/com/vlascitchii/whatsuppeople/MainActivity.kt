package com.vlascitchii.whatsuppeople

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme
import com.vlascitchii.whatsuppeople.navigation.WhatsUpPeopleNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WhatsUpPeopleTheme {
                WhatsUpPeopleNavigation()
            }
        }
    }
}
