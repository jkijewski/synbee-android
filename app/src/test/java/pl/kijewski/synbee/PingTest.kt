package pl.kijewski.synbee

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import pl.kijewski.synbee.data.Ping

// The hub check before pairing: hubs leave SynBee's version out, older ones still send it.
class PingTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test fun readsAPingWithoutVersion() {
        val ping = json.decodeFromString<Ping>("""{"hub":"synbee","api":1}""")
        assertEquals(1, ping.api)
        assertNull(ping.version)
    }

    @Test fun readsAPingWithVersion() {
        assertEquals("1.1.1", json.decodeFromString<Ping>("""{"hub":"synbee","api":1,"version":"1.1.1"}""").version)
    }
}
