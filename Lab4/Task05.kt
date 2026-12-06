fun main() {
    val xs = listOf(2, 1, 7, 4)

    var sumA = 0
    var sumB = 0

    for (x in xs) {
        sumA += x
    }

    for (i in 0 until xs.size) {
        sumB += xs[i]
    }

    println("Sum A = $sumA")
    println("Sum B = $sumB")
}
