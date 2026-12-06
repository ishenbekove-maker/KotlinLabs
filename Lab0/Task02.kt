class Counter(start: Int = 0) {
    private var count = start

    fun value(): Int = count

    fun inc(step: Int = 1) {
        require(step > 0)
        count += step
    }

    fun reset() {
        count = 0
    }
}

fun main() {
    val counter = Counter()

    println(counter.value())

    counter.inc()
    println(counter.value())

    counter.inc(2)
    println(counter.value())

    counter.reset()
    println(counter.value())
}
