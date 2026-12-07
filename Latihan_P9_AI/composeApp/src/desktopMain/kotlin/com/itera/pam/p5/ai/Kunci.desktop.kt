package com.itera.pam.p5.ai

actual fun kunciGemini(): String = System.getenv("GEMINI_API_KEY") ?: ""
