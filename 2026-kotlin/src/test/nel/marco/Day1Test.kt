package nel.marco

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day1Test {

    val day = Day1(useExample = false, useMac = true)
    val example = Day1(useExample = true, useMac = true)

    @Test
    fun answerOne() {
        assertEquals("186276", example.answerOne())
        assertEquals("236505828", day.answerOne())
    }


    @Test
    fun answerTwo() {
        assertEquals("193050", example.answerTwo())
        assertEquals("275757876", day.answerTwo())
    }


    @Test
    fun avgPart1(){
        MarcoUtil.avgTime("day 1 part 1", 5){
            day.answerOne()
        }

        MarcoUtil.avgTime("day 1 part 2",5 ){
            day.answerTwo()
        }
    }
}
