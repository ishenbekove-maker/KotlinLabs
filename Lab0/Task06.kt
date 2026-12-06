open class Vehicle(val brand: String) {
    init {
        require(brand.isNotBlank())
    }

    open fun info() = "Vehicle $brand"
}

class Car(brand: String, val doors: Int) : Vehicle(brand) {
    init {
        require(doors >= 2)
    }

    override fun info() = "Car $brand, doors=$doors"
}

class Bike(brand: String, val gears: Int) : Vehicle(brand) {
    init {
        require(gears >= 1)
    }

    override fun info() = "Bike $brand, gears=$gears"
}

fun printFleet(fleet: List<Vehicle>) {
    for (vehicle in fleet) {
        println(vehicle.info())
    }
}

fun main() {
    val v: Vehicle = Car("Volvo", 4)

    println(v.info())

    printFleet(listOf(v, Bike("Trek", 18)))
}
