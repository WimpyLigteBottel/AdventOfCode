package nel.marco

class Day3(
    useExample: Boolean = false,
    useMac: Boolean = true,
) : Day(dayNumber = 3, useExample = useExample, macBook = useMac) {


    fun createSquarePoints(maxSize: Int): MutableList<List<Point>> {
        require(maxSize > 0) { "maxSize must be > 0" }
        val listOfSquarePoints = mutableListOf<List<Point>>()

        for (i in 1..maxSize) {
            val square = mutableListOf<Point>()

            square.add(Point(0, 0))
            square.add(Point(0, i))
            square.add(Point(i, 0))
            square.add(Point(i, i))

            listOfSquarePoints.add(square)
        }

        for (i in 1..maxSize) {
            val square = mutableListOf<Point>()

            square.add(Point(1, 1))
            square.add(Point(1, i+1))
            square.add(Point(i+1, 1))
            square.add(Point(i+1, i+1))
        }



        return listOfSquarePoints
    }




    override fun answerOne(): String {

        val map = readInput.map { it.toCharArray().map { it.toString() } }

        val squareList = createSquarePoints(map.size - 1)

        val count = squareList
            .filter { points ->
                // counts the corner if it is square
                points.filter { map[it.x][it.y] == "#" }.size == 4
            }
            .count()


        return "$count"
    }

    override fun answerTwo(): String {

        return ""
    }
}
