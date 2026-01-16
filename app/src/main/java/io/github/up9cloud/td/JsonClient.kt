package io.github.up9cloud.td

/**
 * JsonClient wrapper that matches the expected package structure for the TDLib native library.
 * This class provides the exact interface that the native library expects.
 */
class JsonClient {
    // Native client pointer
    private val client: Long

    init {
        try {
            System.loadLibrary("tdjson")
            println("TDLib native library loaded successfully in JsonClient")
            
            // Create the client - this will call the native function
            client = td_json_client_create()
            if (client == 0L) {
                throw RuntimeException("Failed to create TDLib client")
            }
            println("TDLib client created successfully: $client")
        } catch (e: UnsatisfiedLinkError) {
            println("Failed to load TDLib native library: ${e.message}")
            throw e
        } catch (e: Exception) {
            println("Failed to initialize TDLib: ${e.message}")
            throw e
        }
    }

    /**
     * Send a JSON request to TDLib
     */
    fun send(request: String) {
        try {
            td_json_client_send(client, request)
        } catch (e: Exception) {
            println("Failed to send request: ${e.message}")
            throw e
        }
    }

    /**
     * Receive a response from TDLib
     */
    fun receive(timeout: Double): String? {
        return try {
            val result = td_json_client_receive(client, timeout)
            if (result.isNullOrEmpty()) {
                null
            } else {
                result
            }
        } catch (e: Exception) {
            println("Failed to receive response: ${e.message}")
            null
        }
    }

    /**
     * Close the TDLib client
     */
    fun close() {
        try {
            td_json_client_destroy(client)
            println("TDLib client closed successfully")
        } catch (e: Exception) {
            println("Failed to close TDLib client: ${e.message}")
        }
    }

    // Native methods - these will be resolved by JNI to the correct functions
    // The JNI system will look for: Java_io_github_up9cloud_td_JsonClient_td_1json_1client_1create
    // And the native library provides exactly that!
    private external fun td_json_client_create(): Long
    private external fun td_json_client_send(client: Long, request: String)
    private external fun td_json_client_receive(client: Long, timeout: Double): String?
    private external fun td_json_client_destroy(client: Long)

    companion object {
        init {
            try {
                System.loadLibrary("tdjson")
                println("TDLib native library loaded in JsonClient companion object")
            } catch (e: UnsatisfiedLinkError) {
                println("Failed to load TDLib native library in JsonClient companion object: ${e.message}")
            }
        }
    }
}