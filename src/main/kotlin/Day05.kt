fun main() {
    val buttons = readInput("Day05").first().split(" ")
    println(Day05.part1(buttons))
//    println(listOf("[9]", "[*9]", "[bksp]").calculate())
}

object Day05 {
    fun part1(buttons: List<String>): Int {
        val combinations = mutableListOf<List<String>>()
        buttons.forEach { push1 ->
            buttons.forEach { push2 ->
                buttons.forEach { push3 ->
                    combinations.add(listOf(push1, push2, push3))
                }
            }
        }
        return combinations.map { comb ->
            comb.calculate().also {
                println("combination: ${comb} result: $it")
            }
        }.distinct().sum()
    }
}

private fun List<String>.calculate(): Int =
    this.fold(0) { acc, curr ->
        val command = curr.substring(1, curr.length - 1)
        when {
            command == "oct" -> acc.toString(8).toInt()
            command == "bksp" -> {
                acc.toString().dropLast(1).ifEmpty { "0" }.toInt()
            }

            command.startsWith("/") -> (acc / command.substring(1).toInt())
            command.startsWith("*") -> (acc * command.substring(1).toInt())
            command.contains("->") -> {
                val (original, replacement) = command.split("->")
                acc.toString().replace(original, replacement).toInt()
            }

            else -> {
                if (acc == 0) {
                    command.toInt()
                } else {
                    (acc.toString() + command).toInt()
                }
            }
        }
    }
