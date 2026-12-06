fun main() {
    print("Enter char: ")
    val ch = readln()[0]

    when (ch) {
        in '0'..'9' -> println("Digit")
        in 'A'..'Z' -> println("Uppercase")
        in 'a'..'z' -> println("Lowercase")
        else -> println("Other")
    }
}
