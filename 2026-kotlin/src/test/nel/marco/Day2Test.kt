package nel.marco

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day2Test {

    val day = Day2(useExample = false, useMac = true)
    val example = Day2(useExample = true, useMac = true)

    @Test
    fun answerOne() {

        assertEquals("11", example.answerOne())
        assertEquals("3714", day.answerOne())
    }


    @Test
    fun answerTwo() {

        example.updateReadInput(list = mutableListOf("roygbvroygbvroygbv"))
        assertEquals("103", example.answerTwo())
        assertEquals("????", day.answerTwo())
    }


    @Test
    fun avgPart(){
        MarcoUtil.avgTime("day 2 part 1", 5){
            day.answerOne()
        }

        MarcoUtil.avgTime("day 2 part 2",5 ){
            day.answerTwo()
        }
    }
}
