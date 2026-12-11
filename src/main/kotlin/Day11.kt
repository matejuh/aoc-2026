fun main() {
    val input = readInput("Day11")
    println(Day11.part1(input))
}

object Day11 {
    var acc: Long = 2026

    fun part1(input: List<String>): Long {
        input.forEach { s ->
            val (operationString, conditionString) = s.split(" = ")[1].let {
                if (it.contains(" if ")) {
                    it.split(" if ")
                } else {
                    listOf(it, "")
                }
            }
            val operation = when {
                operationString.contains(" + ") -> operationString.split(" + ").map { it.toOperand() }
                    .let { (left, right) -> Add(left, right) }

                operationString.contains(" - ") -> operationString.split(" - ").map { it.toOperand() }
                    .let { (left, right) -> Sub(left, right) }

                else -> error("Invalid operation: $operationString")
            }
            val condition = if (conditionString.isEmpty()) {
                true
            } else {
                val cond = when {
                    conditionString.contains(" < ") -> conditionString.split(" < ").map { it.toOperand() }
                        .let { (left, right) ->
                            LessThan(left, right)
                        }

                    conditionString.contains(" > ") -> conditionString.split(" > ").map { it.toOperand() }
                        .let { (left, right) ->
                            MoreThan(left, right)
                        }

                    else -> error("Invalid condition: $conditionString")
                }
                cond.evaluate()
            }
            if (condition) {
                acc = operation.evaluate()
            }
        }
        return acc
    }

    private fun String.toOperand(): Operand = if (this == "acc") {
        Acc
    } else {
        Number(this.toLong())
    }

    sealed interface Expression
    sealed interface Operand {
        fun getVal(): Long
    }

    data object Acc : Operand {
        override fun getVal(): Long = acc
    }

    data class Number(val value: Long) : Operand {
        override fun getVal(): Long = value
    }

    sealed interface Operation {
        fun evaluate(): Long
    }

    data class Add(val left: Operand, val right: Operand) : Operation {
        override fun evaluate(): Long = left.getVal() + right.getVal()
    }

    data class Sub(val left: Operand, val right: Operand) : Operation {
        override fun evaluate(): Long =
            left.getVal() - right.getVal()
    }

    sealed interface Condition {
        fun evaluate(): Boolean
    }

    data class LessThan(val left: Operand, val right: Operand) : Condition {
        override fun evaluate(): Boolean =
            left.getVal() < right.getVal()
    }

    data class MoreThan(val left: Operand, val right: Operand) : Condition {
        override fun evaluate(): Boolean =
            left.getVal() > right.getVal()
    }
}
