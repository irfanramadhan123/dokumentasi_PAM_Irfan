package com.itera.pam.p3

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "LaporKampus P3") {
        App()
    }
}
