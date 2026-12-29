package kr.hqservice.framework.velocity.core.extension

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GradientTest {
    @Test
    fun gradientUsesSixDigitRgbColorsLikeSolidText() {
        val result = "ab".gradient("0102fe", "104080")
        assertEquals("<s:0102fe>a<s:104080>b".colorize(), result)
    }
}
