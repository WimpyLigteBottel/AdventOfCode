package nel.marco

class Day2(
    useExample: Boolean = false,
    useMac: Boolean = true,
) : Day(dayNumber = 2, useExample = useExample, macBook = useMac) {

    //Colors in order
    val line = "roygbv"

    override fun answerOne(): String {
        val program = readInput.first().toCharArray()

        val totalDistance = executeProgram(program)

        return "$totalDistance"
    }

    private fun executeProgram(input: CharArray): Int {
        var program = input
        var position = 0
        var totalDistance = 0

        while (program.isNotEmpty()) {
            val color = program.take(1).first()
            if (position >= line.length - 1) {
                position = 0
            } else {
                position++
            }
            if (line[position] == color) {
                program = program.copyOfRange(1, program.size)
            }
            totalDistance++
        }
        return totalDistance
    }

    override fun answerTwo(): String {
        val program = readInput.first().toCharArray()

        val mapCount = mutableMapOf<Char, Int>()

        // Count how many of each character there is
        program.forEach {
            mapCount[it] = mapCount.getOrDefault(it, 0) + 1
        }

        val newProgram = mutableListOf<String>()

        newProgram.add("r".repeat(mapCount['r'] ?: 0))
        newProgram.add("v".repeat(mapCount['v'] ?: 0))
        newProgram.add("b".repeat(mapCount['b'] ?: 0))
        newProgram.add("g".repeat(mapCount['g'] ?: 0))
        newProgram.add("y".repeat(mapCount['y'] ?: 0))
        newProgram.add("o".repeat(mapCount['o'] ?: 0))

        var totalDistance = executeProgram(newProgram.joinToString("").toCharArray())

        return "$totalDistance"
    }
}
