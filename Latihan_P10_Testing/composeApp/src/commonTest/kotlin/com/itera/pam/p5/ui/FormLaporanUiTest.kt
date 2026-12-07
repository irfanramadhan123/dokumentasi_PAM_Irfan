package com.itera.pam.p5.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.itera.pam.p5.data.SumberUji
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {

    @Test
    fun kirimAktifSetelahFormDiisi() = runComposeUiTest {
        val vm = FormLaporanViewModel(SumberUji())
        setContent { FormLaporanScreen(selesai = {}, vm = vm) }

        onNodeWithText("Kirim").assertIsNotEnabled()

        onNodeWithText("Judul").performTextInput("AC mati")
        onNodeWithText("Lokasi").performTextInput("GKU 1")

        onNodeWithText("Kirim").assertIsEnabled()
    }
}
