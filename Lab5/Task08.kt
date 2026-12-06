fun main() {
    val ch = readln()[0]

    val result = if (ch in 'a'..'z') {
        'a' + (ch - 'a' + 1) % 26
    } else {
        ch
    }

    println(result)
}
