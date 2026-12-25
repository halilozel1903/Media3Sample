package com.halil.ozel.media3sample

import androidx.media3.common.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleTest {
    @Test
    fun `every sample uses an encrypted connection`() {
        assertTrue(Sample.entries.all { it.url.startsWith("https://") })
    }

    @Test
    fun `the player states have names`() {
        val states = listOf(Player.STATE_IDLE, Player.STATE_BUFFERING, Player.STATE_READY, Player.STATE_ENDED)

        assertEquals(listOf("idle", "buffering", "ready", "ended"), states.map(::stateName))
    }
}
