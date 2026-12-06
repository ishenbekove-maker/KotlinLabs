fun main() {
    val price = readln().toDouble()
    val quantity = readln().toInt()

    var total = 0.0

    total += price * quantity
    total = total * 0.9

    println("Total: $total")
}
