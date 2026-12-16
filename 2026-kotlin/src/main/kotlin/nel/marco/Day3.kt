package nel.marco

data class Square(
    val topLeft: Point,
    val bottomLeft: Point,
    val topRight: Point,
    val bottomRight: Point,
) {

    fun updateValue(map: List<List<String>>): Square = this.copy(
        topLeft = topLeft.updateValueFromMap(map),
        topRight = topRight.updateValueFromMap(map),
        bottomLeft = bottomLeft.updateValueFromMap(map),
        bottomRight = bottomRight.updateValueFromMap(map),
    )
}

class Day3(
    useExample: Boolean = false,
    useMac: Boolean = true,
) : Day(dayNumber = 3, useExample = useExample, macBook = useMac) {

    fun createSquare(point: Point, size: Int = 1): Square = Square(
        topLeft = Point(point.x, point.y),
        topRight = Point(point.x, point.y + size),
        bottomLeft = Point(point.x + size, point.y),
        bottomRight = Point(point.x + size, point.y + size),
    )

    fun createSquarePoints(map: List<List<String>>): MutableList<Square> {
        val maxSize = map.size - 1
        require(maxSize > 0) { "maxSize must be > 0" }

        val listOfSquarePoints = mutableListOf<Square>()
        repeat(maxSize) {
            listOfSquarePoints.addAll(createSquaresOfSize(maxSize, map, it + 1))
        }

        return listOfSquarePoints
    }

    fun createSquarePointsAndRotated(map: List<List<String>>): MutableList<Square> {
        val maxSize = map.size - 1
        require(maxSize > 0) { "maxSize must be > 0" }

        val listOfSquarePoints = mutableListOf<Square>()
        repeat(maxSize) {
            listOfSquarePoints.addAll(createSquaresOfSize(maxSize, map, it + 1))
        }

        return listOfSquarePoints
    }

    private fun createSquaresOfSize(
        maxSize: Int,
        map: List<List<String>>,
        size: Int = 1
    ): MutableList<Square> {
        val listOfSquarePoints = mutableSetOf<Square>()
        for (column in 0 until maxSize) {
            for (row in 0 until maxSize) {
                val value = map[row][column]
                if (value == "#") {
                    runCatching {
                        val square = createSquare(Point(x = column, y = row), size).updateValue(map)
                        listOfSquarePoints.add(square)
                    }
                }
            }
        }

        return listOfSquarePoints.toMutableList()
    }

    override fun answerOne(): String {
        val map = readInput.map { it.toCharArray().map { it.toString() } }

        val squareList = createSquarePoints(map)

        val count = squareList.map { listOf(it.topLeft, it.topRight, it.bottomLeft, it.bottomRight) }.filter { points ->
            // counts the corner if it is square
            points.filter { map[it.y][it.x] == "#" }.size == 4
        }.count()

        return "$count"
    }

    override fun answerTwo(): String {

        val map = readInput.map { it.toCharArray().map { it.toString() } }

        val squareList = createSquarePointsAndRotated(map)

        val count = squareList.map { listOf(it.topLeft, it.topRight, it.bottomLeft, it.bottomRight) }.filter { points ->
            // counts the corner if it is square
            runCatching {
                points.filter { map[it.y][it.x] == "#" }.size == 4
            }.getOrNull() ?: false
        }.count()

        return "$count"



        return ""
    }
}
