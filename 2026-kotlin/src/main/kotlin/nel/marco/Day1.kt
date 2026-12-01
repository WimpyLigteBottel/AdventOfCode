package nel.marco


class Day1(
    useExample: Boolean = false,
    useMac: Boolean = true,
) : Day(dayNumber = 1, useExample = useExample, macBook = useMac) {
    override fun answerOne(): String {

        val list = mutableMapOf<Int, Int>()

        readInput.forEach {
            list[it.toInt()] = list.getOrDefault(it.toInt(), 0) + 1
        }

        val sorted = list.map {
            it.key to it.value
        }.sortedByDescending { it.second}
            .take(3)


        return "${sorted[0].first * sorted[1].first * sorted[2].first}"
    }

    override fun answerTwo(): String {

        val list = mutableMapOf<Int, Int>()

        readInput.forEach {
            list[it.toInt()] = list.getOrDefault(it.toInt(), 0) + 1
        }

        val sorted = list.map {
            it.key to it.value
        }.sortedBy { it.second}
            .take(3)


        return "${sorted[0].first * sorted[1].first * sorted[2].first}"
    }

}
