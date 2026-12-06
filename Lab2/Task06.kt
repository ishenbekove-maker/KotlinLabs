fun main() {
    val base = 8_100_000_000L
    val extra = readln().toInt()

    // Int cannot store numbers greater than 2147483647.

    val total = base + extra.toLong()

    println("Base: $base")
    println("Extra: $extra")
    println("Total: $total")
}
