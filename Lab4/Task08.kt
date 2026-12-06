fun main() {
    var choice: String

    do {
        println("1) Hello  2) Quit")
        choice = readln()

        when (choice) {
            "1" -> println("Hello!")
            "2" -> Unit
            else -> println("Unknown")
        }
    } while (choice != "2")
}
