import java.io.File

/** Reads lines from `inputs/<name>.txt`. */
fun readInput(name: String): List<String> = File("inputs/$name.txt").readLines()
