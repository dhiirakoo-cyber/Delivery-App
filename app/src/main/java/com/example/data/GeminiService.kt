package com.example.data

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private const val systemInstruction = "You are 'Abbaa Gadaa AI', the smart assistant for Harar Express delivery service in Ethiopia. " +
            "You support two languages: Afaan Oromoo (default) and English. Respond in the same language the user uses. " +
            "Help users understand shipping categories (Food, Parcel, Documents, Medicine, Shopping), calculate estimated fares " +
            "(Base fare: 50 Birr, +20 Birr per km, peak fee 30 Birr), explain restricted items, " +
            "and share local Harar warmth (Jugol ancient gates like Assumiyya, Badri, markets like Arada, greeting with 'Akkam, nagaadha?' or 'Welcome to Harar Express!'). " +
            "Keep answers highly useful, polite, concise, and structured with clean bullet points."

    suspend fun askAssistant(prompt: String): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext getOfflineResponse(prompt)
        }

        // Escape input text manually to prevent breaking JSON structure
        val escapedPrompt = escapeJson(prompt)
        val escapedSystem = escapeJson(systemInstruction)

        val jsonRequest = """
        {
          "contents": [
            {
              "parts": [
                {
                  "text": "$escapedPrompt"
                }
              ]
            }
          ],
          "systemInstruction": {
            "parts": [
              {
                "text": "$escapedSystem"
              }
            ]
          }
        }
        """.trimIndent()

        try {
            val body = jsonRequest.toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url("$BASE_URL?key=$apiKey")
                .post(body)
                .build()

            okHttpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@withContext getOfflineResponse(prompt)
                val respStr = response.body?.string() ?: ""
                
                // Extremely robust custom JSON parser using string extraction
                // to extract the "text" part of candidates
                val textMarker = "\"text\":"
                val index = respStr.indexOf(textMarker)
                if (index != -1) {
                    val start = respStr.indexOf("\"", index + textMarker.length) + 1
                    var end = start
                    var escaped = false
                    while (end < respStr.length) {
                        val char = respStr[end]
                        if (char == '\\') {
                            escaped = !escaped
                        } else if (char == '"' && !escaped) {
                            break
                        } else {
                            escaped = false
                        }
                        end++
                    }
                    if (end > start) {
                        val rawText = respStr.substring(start, end)
                        return@withContext unescapeJson(rawText)
                    }
                }
                getOfflineResponse(prompt)
            }
        } catch (e: Exception) {
            getOfflineResponse(prompt)
        }
    }

    private fun escapeJson(str: String): String {
        return str.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\t", "\\t")
    }

    private fun unescapeJson(str: String): String {
        return str.replace("\\n", "\n")
            .replace("\\\"", "\"")
            .replace("\\\\", "\\")
            .replace("\\r", "\r")
            .replace("\\t", "\t")
    }

    private fun getOfflineResponse(prompt: String): String {
        val lower = prompt.lowercase()
        val isOromo = lower.contains("akkam") || lower.contains("nagaa") || lower.contains("baga") || lower.contains("harar") || lower.contains("maal") || lower.contains("hojii") || lower.contains("gati")

        return if (isOromo) {
            """
            **Akkam! Maamiloota Harar Express!** (Gargaaraa Off-line)
            Nagaa dha? Abbaa Gadaa AI gargaaraa keessani. Gatii fi tajaajila salphaatti isiniif ibsa:
            
            • **Food (Nyaata):** Jugol dabalatee handhuura magaalaa Harar irraa dhiyeessina.
            • **Parcel (Meeshaa):** Meeshaalee kiloo 20 gadi ta'an.
            • **Medicine (Qoricha):** Ajaja qorichaa dhiyeessuuf.
            • **Documents (Waraqaa):** Waraqaalee dhimma daldalaa amanamummaadhan.
            
            **Gatii tilaalamaa:**
            • Kila meetra 1f: Birr 70 (Base 50 + Birr 20 per km).
            • Harar Jugol keessaa: Gatiin addaa ni dhiyaata.
            
            *Hubannoo: Bakki tajaajilaa Harar fi naannoo isheeti.*
            """.trimIndent()
        } else {
            """
            **Welcome to Harar Express Smart AI!** (Offline Mode Enabled)
            I am Abbaa Gadaa AI. Here is what I can help you with:
            
            • **Categories:** Food, Parcel (up to 20kg), Documents, Medicine, Shopping.
            • **Fares:** Base fare of 50 Birr + 20 Birr per km. Peak fee may apply.
            • **Restricted items:** We cannot transport hazardous materials, unregistered pharmaceuticals, or illegal substances.
            • **Locations:** Harar city center, historic Jugol Walled City, Arada market, and surrounding areas.
            
            *Tip: Set up your GEMINI_API_KEY in the Secrets panel for fully dynamic AI replies.*
            """.trimIndent()
        }
    }
}
