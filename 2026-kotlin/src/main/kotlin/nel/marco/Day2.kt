package nel.marco

class Day2(
    useExample: Boolean = false,
    useMac: Boolean = true,
) : Day(dayNumber = 2, useExample = useExample, macBook = useMac) {
    override fun answerOne(): String {
        var program = readInput.first()
        var line = "roygbv"

        var position = 0

        var totalDistance = executeProgram(program, position, line)

        return "$totalDistance"
    }

    private fun executeProgram(
        program: String,
        position: Int,
        line: String,
    ): Int {
        var program1 = program
        var position1 = position
        var totalDistance = 0

        while (program1.isNotEmpty()) {
            val color = program1.take(1).first()
            if (position1 >= line.length - 1) {
                position1 = 0
            } else {
                position1++
            }
            if (line[position1] == color) {
                program1 = program1.drop(1)
            }
            totalDistance++
        }
        return totalDistance
    }

    override fun answerTwo(): String {
        var program = readInput.first().split("").filter { it.isNotBlank() }

        val newPogram = mutableListOf<String>()
        newPogram.addAll(program.filter { it == "r" })
        newPogram.addAll(program.filter { it == "v" })
        newPogram.addAll(program.filter { it == "b" })
        newPogram.addAll(program.filter { it == "g" })
        newPogram.addAll(program.filter { it == "y" })
        newPogram.addAll(program.filter { it == "o" })

        println(newPogram)

        var totalDistance = executeProgram(newPogram.joinToString(""), 0, "roygbv")

        return "$totalDistance"
    }
}
