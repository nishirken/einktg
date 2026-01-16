package com.example.einktg.data.api

import io.github.up9cloud.td.JsonClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject

interface TelegramApi {
    suspend fun setTdlibParameters(apiId: String, apiHash: String)
    suspend fun setAuthenticationPhoneNumber(phoneNumber: String)
    suspend fun checkAuthenticationCode(code: String)
    suspend fun checkAuthenticationPassword(password: String)
    suspend fun getChats(limit: Int = 100)
    fun receiveUpdates(): Flow<String>
    fun close()
}

class TelegramApiImpl(private val jsonClient: JsonClient) : TelegramApi {

    private fun logJsonResponse(methodName: String, response: String?) {
        if (response != null) {
            try {
                val jsonResponse = JSONObject(response)
                println("═══════════════════════════════════════")
                println("$methodName:")
                println("───────────────────────────────────────")
                println("Type: ${jsonResponse.optString("@type")}")
                println("───────────────────────────────────────")
                println(jsonResponse.toString(2))
                println("═══════════════════════════════════════")
            } catch (e: Exception) {
                println("$methodName (raw): $response")
            }
        } else {
            println("$methodName: null")
        }
    }

    private fun sendAndLogRequest(methodName: String, request: String) {
        try {
            println("→ $methodName Request:")
            println(JSONObject(request).toString(2))
        } catch (e: Exception) {
            println("→ $methodName Request (raw): $request")
        }
        jsonClient.send(request)
    }

    override suspend fun setTdlibParameters(apiId: String, apiHash: String) {
        val request = JSONObject().apply {
            put("@type", "setTdlibParameters")
            put("parameters", JSONObject().apply {
                put("database_directory", "/data/data/com.example.einktg/files")
                put("files_directory", "/data/data/com.example.einktg/files")
                put("use_message_database", true)
                put("use_chat_info_database", true)
                put("use_file_database", true)
                put("use_secret_chats", false)
                put("api_id", apiId.toInt())
                put("api_hash", apiHash)
                put("system_language_code", "en")
                put("device_model", "Android")
                put("application_version", "1.0")
            })
        }.toString()
        sendAndLogRequest("setTdlibParameters", request)
    }

    override suspend fun setAuthenticationPhoneNumber(phoneNumber: String) {
        val request = JSONObject().apply {
            put("@type", "setAuthenticationPhoneNumber")
            put("phone_number", phoneNumber)
        }.toString()
        sendAndLogRequest("setAuthenticationPhoneNumber", request)
    }

    override suspend fun checkAuthenticationCode(code: String) {
        val request = JSONObject().apply {
            put("@type", "checkAuthenticationCode")
            put("code", code)
        }.toString()
        sendAndLogRequest("checkAuthenticationCode", request)
    }

    override suspend fun checkAuthenticationPassword(password: String) {
        val request = JSONObject().apply {
            put("@type", "checkAuthenticationPassword")
            put("password", password)
        }.toString()
        sendAndLogRequest("checkAuthenticationPassword", request)
    }

    override suspend fun getChats(limit: Int) {
        val request = JSONObject().apply {
            put("@type", "getChats")
            put("limit", limit)
        }.toString()
        sendAndLogRequest("getChats", request)
    }

    override fun receiveUpdates(): Flow<String> = flow {
        while (true) {
            val update = jsonClient.receive(1.0)
            if (update != null) {
                logJsonResponse("Update", update)
                emit(update)
            }
        }
    }

    override fun close() {
        jsonClient.close()
    }
}