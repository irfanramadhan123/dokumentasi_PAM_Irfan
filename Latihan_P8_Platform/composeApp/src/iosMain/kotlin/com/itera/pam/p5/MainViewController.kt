package com.itera.pam.p5

import com.itera.pam.p5.data.DriverFactory
import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController { App(DriverFactory()) }
