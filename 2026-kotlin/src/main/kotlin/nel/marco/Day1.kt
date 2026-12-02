package nel.marco

import kotlin.Int as Count
import kotlin.String as ContainerId


class Day1(
    useExample: Boolean = false,
    useMac: Boolean = true,
) : Day(dayNumber = 1, useExample = useExample, macBook = useMac) {
    override fun answerOne(): ContainerId {

        val list = populateContainers()

        return list
            .entries
            .sortedByDescending { it.value } // sort it accordingly (most common will be first)
            .take(3) // Take only
            .fold(1L) { acc, i -> acc * i.key.toInt() }
            .toString()
    }

    private fun populateContainers(): MutableMap<ContainerId, Count> {
        val list = mutableMapOf<ContainerId, Count>()

        readInput.asSequence()
            .forEach {
                var current = list.getOrDefault(it, 0)
                list[it] = ++current
            }

        return list
    }

    override fun answerTwo(): ContainerId {
        val list = populateContainers()

        return list
            .entries
            .sortedBy { it.value } // sort it accordingly (most common will be first)
            .take(3) // Take only
            .fold(1L) { acc, i -> acc * i.key.toInt() }
            .toString()
    }

}
