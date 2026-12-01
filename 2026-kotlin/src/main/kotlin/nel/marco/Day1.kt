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

        return list
            .map { it.key to it.value } // make pairs to make it easier
            .sortedByDescending { it.second } // sort it accordingly (most common will be first)
            .take(3) // Take only
            .fold(1L) { acc, i -> acc * i.first }
            .toString()
    }

    override fun answerTwo(): String {

        val list = mutableMapOf<Int, Int>()

        readInput.forEach {
            list[it.toInt()] = list.getOrDefault(it.toInt(), 0) + 1
        }

        return list
            .map { it.key to it.value } // make pairs to make it easier
            .sortedBy { it.second } // sort it accordingly (most common will be first)
            .take(3) // Take only
            .fold(1L) { acc, i -> acc * i.first }
            .toString()
    }

}
