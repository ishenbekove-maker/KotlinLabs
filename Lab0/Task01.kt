class Sensor(val id: String, var reading: Double) {
    init {
        require(id.isNotBlank())
        require(reading.isFinite())
    }

    fun update(reading: Double) {
        require(reading.isFinite())
        this.reading = reading
    }

    override fun toString(): String {
        return "Sensor(id=$id, reading=$reading)"
    }
}

fun main() {
    val s1 = Sensor("S1", 20.5)
    val s2 = Sensor("S2", 30.0)

    s1.update(25.5)

    println(s1)
    println(s2)
}
