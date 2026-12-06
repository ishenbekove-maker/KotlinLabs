
// Task 1
fun task1() {
    print("Enter score: ")
    val score = readln().toInt()

    if (score >= 50) {
        println("Pass")
    } else {
        println("Fail")
    }
}

// Task 2
fun task2() {
    val temperature = readln().toInt()

    if (temperature < 0) {
        println("Freezing")
    } else if (temperature <= 14) {
        println("Cold")
    } else if (temperature <= 24) {
        println("Mild")
    } else {
        println("Warm")
    }
}

// Task 3
fun task3() {
    val age = readln().toInt()
    val hasTicket = readln() == "yes"

    if (age >= 12 && hasTicket) {
        println("Enter")
    } else if (age < 12) {
        println("Too young")
    } else {
        println("Need a ticket")
    }
}

// Task 4
fun task4() {
    val age = readln().toInt()

    if (age < 13 || age > 65) {
        println("Discount")
    } else {
        println("Regular")
    }
}

// Task 5
fun task5() {
    val a = readln().toInt()
    val b = readln().toInt()

    val max = if (a > b) a else b

    println("max = $max")
}

// Task 6
fun task6() {
    val score = readln().toInt()

    val grade = when (score) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        in 60..69 -> "D"
        else -> "F"
    }

    println("Grade: $grade")
}

// Task 7
fun task7() {
    val n = readln().toInt()

    val label = when {
        n < 0 -> "negative"
        n == 0 -> "zero"
        n % 2 == 0 -> "positive even"
        else -> "positive odd"
    }

    println(label)
}

// Task 8 - Challenge
fun task8() {
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    val result = when {
        a <= b && b <= c -> "$a $b $c"
        a <= c && c <= b -> "$a $c $b"
        b <= a && a <= c -> "$b $a $c"
        b <= c && c <= a -> "$b $c $a"
        c <= a && a <= b -> "$c $a $b"
        else -> "$c $b $a"
    }

    println(result)
}

// Main program
fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "1" -> task1()
        "2" -> task2()
        "3" -> task3()
        "4" -> task4()
        "5" -> task5()
        "6" -> task6()
        "7" -> task7()
        "8" -> task8()
        else -> {
            println("Choose a task from 1 to 8:")
            when (readln()) {
                "1" -> task1()
                "2" -> task2()
                "3" -> task3()
                "4" -> task4()
                "5" -> task5()
                "6" -> task6()
                "7" -> task7()
                "8" -> task8()
                else -> println("Invalid task")
            }
        }
    }
}
