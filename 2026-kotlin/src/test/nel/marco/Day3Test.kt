package nel.marco

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day3Test {

    val day = Day3(useExample = false, useMac = true)
    val example = Day3(useExample = true, useMac = true)

    @Test
    fun answerOne() {

        assertEquals("???", example.answerOne())
        assertEquals("???", day.answerOne())
    }


    @Test
    fun answerTwo() {

        assertEquals("???", example.answerTwo())
        assertEquals("???", day.answerTwo())
    }


    @Test
    fun avgPart(){
        MarcoUtil.avgTime("day 3 part 1", 5){
            day.answerOne()
        }

        MarcoUtil.avgTime("day 3 part 2",5 ){
            day.answerTwo()
        }
    }
}
