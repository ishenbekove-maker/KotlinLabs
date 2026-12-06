fun main() {
    print("Enter numbers: ")
    val numbers = readln().split(" ")
    var sum = 0

    for (number in numbers) {
        if (number.isNotEmpty()) {
            sum += number.toInt()
        }
    }

    println("Sum = $sum")
}
