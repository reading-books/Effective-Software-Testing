package ch2

import org.junit.jupiter.api.Test
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SubstringBetweenTest {

    private fun call(
        str: String?,
        open: String?,
        close: String?
    ): List<String>? {
        return SubstringsBetween.substringBetween(str, open, close)
    }

    @Test
    fun testNullParams() {
        assertNull(call(null, "a", "Qw"))
        assertNull(SubstringsBetween.substringBetween(null, null, "b"))
        assertNull(SubstringsBetween.substringBetween(null, "a", null))
    }

    @Test
    fun testNormalString() {
        val str = "aqcawcaec"
        val open = "a"
        val close = "c"

        assertTrue { call(str, open, close)!! == listOf("q", "w", "e") }
    }

    @Test
    fun testMultiTag() {
        val str = "avqwerave"
        val open = "av"
        val close = "ave"

        assertTrue { call(str, open, close)!! == listOf("qwer") }
    }

    @Test
    fun testNoEndTag() {
        val str = "opencontent"
        val open = "open"
        val close = "close"

        assertTrue { call(str, open, close) == null }
    }

    @Test
    fun testNoOpenTag() {
        val str = "opencontentclose"
        val open = "xopen"
        val close = "close"

        assertTrue { call(str, open, close) == null }
    }

    @Test
    fun testDuplicated() {
        val str = "abc"
        val open = "ab"
        val close = "bc"

        assertTrue { call(str, open, close) == null }
    }

    @Test
    fun testNoContent() {
        val str = "openclose"
        val open = "open"
        val close = "close"

        assertTrue { call(str, open, close)!! == listOf("") }
    }
}