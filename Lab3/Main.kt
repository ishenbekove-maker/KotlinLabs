
open class Vehicle(val brand: String) {
    init {
        require(brand.isNotBlank())
    }

    open fun info(): String = "Vehicle $brand"

    open fun maxSpeedKmh(): Int = 0
}

class Car(brand: String, val doors: Int) : Vehicle(brand) {
    init {
        require(doors >= 2)
    }

    override fun info(): String =
        "Car $brand, doors=$doors"

    override fun maxSpeedKmh(): Int = 220
}

class Bike(brand: String, val gears: Int) : Vehicle(brand) {
    init {
        require(gears >= 1)
    }

    override fun info(): String =
        "Bike $brand, gears=$gears"

    override fun maxSpeedKmh(): Int = 40
}

fun main() {
    val car = Car("Toyota", 4)
    val bike = Bike("Trek", 18)

    println(car.info())
    println("Max speed: ${car.maxSpeedKmh()} km/h")

    println(bike.info())
    println("Max speed: ${bike.maxSpeedKmh()} km/h")
}
