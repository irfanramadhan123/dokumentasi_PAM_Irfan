package com.itera.pam.p5

import com.itera.pam.p5.data.DriverFactory
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "LaporKampus P7") {
        App(DriverFactory())
    }
}
