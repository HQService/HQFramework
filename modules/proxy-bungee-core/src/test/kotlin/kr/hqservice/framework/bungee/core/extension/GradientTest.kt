package kr.hqservice.framework.bungee.core.extension

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GradientTest {
    @Test
    fun singleCharacterUsesTheStartColor() {
        assertEquals("<s:ff0000>a".colorize(), "a".gradient("ff0000", "0000ff"))
    }

    @Test
    fun gradientReachesBothEndpointsWithUnevenSteps() {
        val expected = "<s:ff0000>a<s:800080>b<s:0000ff>c".colorize()
        assertEquals(expected, "<g:ff0000>abc</g:0000ff>".colorize())
    }
}
