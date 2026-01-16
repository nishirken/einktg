package com.example.einktg.core.utils

import android.content.Context
import java.io.File
import java.io.FileInputStream
import java.util.Properties

object Config {
    private var _apiId: String? = null
    private var _apiHash: String? = null
    
    val apiId: String
        get() = _apiId ?: throw IllegalStateException("Config not initialized. Call Config.init() first.")
    
    val apiHash: String
        get() = _apiHash ?: throw IllegalStateException("Config not initialized. Call Config.init() first.")
    
    fun init(context: Context) {
        try {
            // Try to read from assets first (for production)
            val inputStream = try {
                context.assets.open(".env")
            } catch (e: Exception) {
                // Fallback to external storage for development
                val envFile = File("/android_asset/.env")
                if (envFile.exists()) {
                    FileInputStream(envFile)
                } else {
                    // Last resort - use hardcoded values for development
                    loadFromHardcodedValues()
                    return
                }
            }
            
            val properties = Properties()
            inputStream.use { 
                properties.load(it)
            }
            
            _apiId = properties.getProperty("API_ID")?.trim()
            _apiHash = properties.getProperty("API_HASH")?.trim()
            
            if (_apiId.isNullOrEmpty() || _apiHash.isNullOrEmpty()) {
                throw IllegalStateException("API_ID or API_HASH not found in .env file")
            }
            
        } catch (e: Exception) {
            // For development, fall back to hardcoded values
            loadFromHardcodedValues()
        }
    }
    
    private fun loadFromHardcodedValues() {
        // These should be replaced with your actual values during development
        _apiId = "30808228"
        _apiHash = "4e1cb190f78eea34a15a55b685e48b07"
    }
    
    fun isInitialized(): Boolean {
        return _apiId != null && _apiHash != null
    }
}