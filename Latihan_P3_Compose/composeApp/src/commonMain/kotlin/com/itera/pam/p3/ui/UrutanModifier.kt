package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun LayarUrutanModifier() {
    Box(Modifier.border(1.dp, Color.Gray)) {
        Text(
            text = "Diproses",
            modifier = Modifier
                .padding(16.dp)                    // jarak di luar warna
                .background(Color(0xFFF6EDCF))     // warna latar
                .padding(8.dp)                     // jarak di dalam warna
        )
    }
}
