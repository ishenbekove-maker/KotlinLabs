open class Vehicle(val brand: String) {
    init {
        require(brand.isNotBlank())
    }
}

class Car(brand: String, val doors: Int) : Vehicle(brand) {
    init {
        require(doors >= 2)
    }
}

class Bike(brand: String, val gears: Int) : Vehicle(brand) {
    init {
        require(gears >= 1)
    }
}

fun doorsOrZero(v: Vehicle): Int {
    return if (v is Car) v.doors else 0
}

fun main() {
    val car: Vehicle = Car("Toyota", 4)
    val bike: Vehicle = Bike("X", 3)

    println(doorsOrZero(car))
    println(doorsOrZero(bike))

    val c = bike as? Car
    println(c)

    // val unsafe = bike as Car
    // This would throw ClassCastException.
}
