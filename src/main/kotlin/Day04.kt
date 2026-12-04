fun main() {
    val barcodes = readInput("Day04")
//    println(Day04.part1(barcodes))
    println(Day04.part2(barcodes.joinToString("")))
}

object Day04 {
    fun part1(barcodes: List<String>): Int =
        barcodes.sumOf { barcode ->
            (1..barcode.length).first { chunksize ->
                val chunks = barcode.chunked(chunksize)
                println("chunks: $chunks")
                val pattern = chunks.reduce { acc, chunk ->
                    acc.mapIndexed { index, ch ->
                        val chunkChar = if (index < chunk.length) {
                            chunk[index]
                        } else {
                            '?'
                        }
                        if (ch == chunkChar) {
                            ch
                        } else if (ch == '?') {
                            chunkChar
                        } else if (chunkChar == '?') {
                            ch
                        } else {
                            null
                        }
                    }.joinToString("")
                }
                if (pattern.isEmpty()) {
                    false
                } else {
                    println("barcode: ${barcode} pattern: $pattern")
                    chunks.all { it.eq(pattern) }.also {
                        if (it) {
                            println("barcode: ${barcode} pattern: $pattern size: ${pattern.length}")
                        }
                    }
                }
            }
        }

    fun part2(barcode: String): Int =
            (1..barcode.length).first { chunksize ->
                val chunks = barcode.chunked(chunksize)
                println("chunks: $chunks")
                val pattern = chunks.reduce { acc, chunk ->
                    acc.mapIndexed { index, ch ->
                        val chunkChar = if (index < chunk.length) {
                            chunk[index]
                        } else {
                            '?'
                        }
                        if (ch == chunkChar) {
                            ch
                        } else if (ch == '?') {
                            chunkChar
                        } else if (chunkChar == '?') {
                            ch
                        } else {
                            null
                        }
                    }.joinToString("")
                }
                if (pattern.isEmpty()) {
                    false
                } else {
                    println("barcode: ${barcode} pattern: $pattern")
                    chunks.all { it.eq(pattern) }.also {
                        if (it) {
                            println("barcode: ${barcode} pattern: $pattern size: ${pattern.length}")
                        }
                    }
                }
            }
}

private fun String.eq(other: String): Boolean {
    println("Equal $this to $other")
    this.forEachIndexed { index, ch ->
        if (ch != other[index] && ch != '?' && other[index] != '?') {
            return false
        }
    }
    return true
}

