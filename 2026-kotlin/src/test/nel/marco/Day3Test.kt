package nel.marco

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day3Test {

    val day = Day3(useExample = false, useMac = true)
    val example = Day3(useExample = true, useMac = true)

    @Test
    fun answerOne() {
        assertEquals("2", example.answerOne())
        assertEquals("273", day.answerOne())
    }


    @Test
    fun `testing squares 1 bigger and rotated is included there should be 1`() {
        example.updateReadInput(
            mutableListOf(
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#.."
            )
        )

        assertEquals("1", example.answerTwo())
    }

    @Test
    fun answerTwo() {

        assertEquals("???", example.answerTwo())
        assertEquals("???", day.answerTwo())
    }


    @Test
    fun avgPart() {
        MarcoUtil.avgTime("day 3 part 1", 5) {
            day.answerOne()
        }

        MarcoUtil.avgTime("day 3 part 2", 5) {
            day.answerTwo()
        }
    }
}
