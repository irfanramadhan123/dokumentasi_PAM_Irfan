package com.itera.pam.p5

import com.itera.pam.p5.data.DriverFactory
import com.itera.pam.p5.ui.TombolFoto
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(Modifier.statusBarsPadding()) {
                TombolFoto { }
                App(DriverFactory(applicationContext))
            }
        }
    }
}
