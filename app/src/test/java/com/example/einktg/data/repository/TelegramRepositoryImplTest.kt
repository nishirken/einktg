package com.example.einktg.data.repository

import com.example.einktg.data.api.TelegramApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class TelegramRepositoryImplTest {

    @Test
    fun `startAuthorization calls setTdlibParameters on API`() = runTest {
        // Given
        val fakeApi = FakeTelegramApi()
        val repository = TelegramRepositoryImpl(fakeApi)
        val testApiId = "12345"
        val testApiHash = "abcdef123456"

        // When
        repository.startAuthorization(testApiId, testApiHash)

        // Then
        assertEquals(1, fakeApi.setTdlibParametersCalls.size)
        val call = fakeApi.setTdlibParametersCalls.first()
        assertEquals(testApiId, call.first)
        assertEquals(testApiHash, call.second)
    }
}

/**
 * Fake implementation of TelegramApi for testing.
 * Captures all method calls instead of actually executing them.
 */
private class FakeTelegramApi : TelegramApi {
    val setTdlibParametersCalls = mutableListOf<Pair<String, String>>()

    override suspend fun setTdlibParameters(apiId: String, apiHash: String) {
        setTdlibParametersCalls.add(apiId to apiHash)
    }

    override suspend fun setAuthenticationPhoneNumber(phoneNumber: String) {
        // Capture if needed
    }

    override suspend fun checkAuthenticationCode(code: String) {
        // Capture if needed
    }

    override suspend fun checkAuthenticationPassword(password: String) {
        // Capture if needed
    }

    override suspend fun getChats(limit: Int) {
        // Capture if needed
    }

    override fun receiveUpdates(): Flow<String> {
        return emptyFlow()
    }

    override fun close() {
        // No-op for tests
    }
}
