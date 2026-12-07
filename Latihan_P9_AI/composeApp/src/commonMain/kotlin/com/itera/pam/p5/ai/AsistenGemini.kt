package com.itera.pam.p5.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json

const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"
const val GEMINI_MODEL = "gemini-4-hydrogen"
const val URL_GEMINI = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"

fun buatHttpClient() = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true; explicitNulls = false }) }
    install(HttpTimeout) {
        requestTimeoutMillis = 60_000
        socketTimeoutMillis = 60_000
    }
}

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(isi: String): Result<SaranLaporan> = try {
        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(isi)))
        }.body()
        val teks = jawab.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")
        Result.success(json.decodeFromString<SaranLaporan>(teks))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
