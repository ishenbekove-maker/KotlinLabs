fun main() {
    val small: Byte = 100
    val medium: Short = 20_000

    val sum = small + medium

    println(sum)
    println("Type: Int")

    // Changing small to 200 causes a compilation error
    // because Byte ranges from -128 to 127.
}
