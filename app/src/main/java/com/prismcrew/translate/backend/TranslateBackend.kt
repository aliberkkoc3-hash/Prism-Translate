package com.prismcrew.translate.backend

import com.prismcrew.translate.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class LanguageOption(
    val code: String,
    val name: String,
    val flag: String
)

data class TranslationResponse(
    val translation: String,
    val elapsedSeconds: String
)

object TranslateBackend {
    private val groqHost = listOf("api", "groq", "com").joinToString(".")
    private val baseUrl = "https://$groqHost/openai/v1"
    private const val MODEL_ID = "openai/gpt-oss-120b"

    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()

    val supportedLanguages = listOf(
        LanguageOption("tr", "Türkçe", "🇹🇷"),
        LanguageOption("en", "İngilizce", "🇬🇧"),
        LanguageOption("es", "İspanyolca", "🇪🇸")
    )

    private val englishLangNames = mapOf(
        "tr" to "Turkish",
        "en" to "English",
        "es" to "Spanish"
    )

    fun sanitizePrivateData(text: String): String {
        val emailRegex = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
        return text.replace(emailRegex, "[E-POSTA GİZLENDİ]")
    }

    // Groq API Bağlantı ve Ping Kontrolü
    suspend fun pingServer(): Result<Long> = withContext(Dispatchers.IO) {
        try {
            val apiKey = BuildConfig.GROQ_API_KEY.trim()
            if (apiKey.isEmpty()) {
                return@withContext Result.failure(Exception("local.properties içinde GROQ_API_KEY eksik"))
            }

            val t0 = System.currentTimeMillis()
            val request = Request.Builder()
                .url("$baseUrl/models")
                .header("Authorization", "Bearer $apiKey")
                .get()
                .build()

            client.newCall(request).execute().use { response ->
                if (response.isSuccessful) {
                    val pingMs = System.currentTimeMillis() - t0
                    Result.success(pingMs)
                } else {
                    Result.failure(Exception("Groq HTTP ${response.code}"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Doğrudan Groq openai/gpt-oss-120b Çeviri İsteği
    suspend fun translateText(
        text: String,
        sourceLang: String,
        targetLang: String
    ): Result<TranslationResponse> = withContext(Dispatchers.IO) {
        try {
            val apiKey = BuildConfig.GROQ_API_KEY.trim()
            if (apiKey.isEmpty()) {
                return@withContext Result.failure(Exception("GROQ_API_KEY bulunamadı!"))
            }

            val startTime = System.currentTimeMillis()
            val cleanText = sanitizePrivateData(text.trim())
            val srcName = englishLangNames[sourceLang] ?: sourceLang
            val tgtName = englishLangNames[targetLang] ?: targetLang

            val systemMessage = JSONObject().apply {
                put("role", "system")
                put(
                    "content",
                    "You are a professional translator. Translate the user's text from $srcName to $tgtName. Output ONLY the translated text without any explanation, quotes, or extra words."
                )
            }

            val userMessage = JSONObject().apply {
                put("role", "user")
                put("content", cleanText)
            }

            val payload = JSONObject().apply {
                put("model", MODEL_ID)
                put("messages", JSONArray().apply {
                    put(systemMessage)
                    put(userMessage)
                })
                put("temperature", 0.2)
            }.toString()

            val request = Request.Builder()
                .url("$baseUrl/chat/completions")
                .header("Authorization", "Bearer $apiKey")
                .header("Content-Type", "application/json")
                .post(payload.toRequestBody("application/json; charset=utf-8".toMediaType()))
                .build()

            client.newCall(request).execute().use { response ->
                val bodyString = response.body?.string() ?: "{}"
                if (!response.isSuccessful) {
                    return@withContext Result.failure(Exception("Groq Hatası (${response.code})"))
                }

                val json = JSONObject(bodyString)
                val choices = json.optJSONArray("choices")
                if (choices != null && choices.length() > 0) {
                    val translated = choices
                        .getJSONObject(0)
                        .getJSONObject("message")
                        .getString("content")
                        .trim()

                    val elapsed = String.format("%.2f", (System.currentTimeMillis() - startTime) / 1000.0)
                    Result.success(TranslationResponse(translated, elapsed))
                } else {
                    Result.failure(Exception("Beklenmeyen Groq yanıtı"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
