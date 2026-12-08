fun main() {
//    val seed = "abcde"
//    val passwordStart = 60
//    val passwordLength = 8
    val seed = "njdpgsrw"
    val passwordStart = 1342
    val passwordLength = 16
    println(Day08.part1(seed, passwordStart, passwordLength))
}

object Day08 {
    fun part1(seed: String, passwordStart: Int, passwordLength: Int): String {
        var step = 0
        var string = seed
        do {
            val add = string.substring(step, step + step + 1).reversed()
            string = string + add
            step++
            println(string)
        } while (string.length < passwordStart + passwordLength)
        return string.substring(passwordStart - 1, passwordStart - 1 + passwordLength)
    }
}
