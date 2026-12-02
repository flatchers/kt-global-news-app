package com.example.globalnews

import com.example.globalnews.presentation.navigation.Screen
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun screen_serialization_test() {
        val screen: Screen = Screen.Login
        val json = Json.encodeToString(serializer<Screen>(), screen)
        assertNotNull(json)
    }
}