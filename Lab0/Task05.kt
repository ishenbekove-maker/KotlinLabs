open class Parcel(val id: String, val weightKg: Double) {
    init {
        require(id.isNotBlank())
        require(weightKg.isFinite() && weightKg > 0)
    }

    open fun shippingCost(): Double = weightKg * 2.0
}

class ExpressParcel(id: String, weightKg: Double) :
    Parcel(id, weightKg) {
    override fun shippingCost() = super.shippingCost() + 15.0
}

class EconomyParcel(id: String, weightKg: Double) :
    Parcel(id, weightKg) {
    override fun shippingCost() = super.shippingCost() * 0.8
}

fun totalShipping(parcels: List<Parcel>): Double {
    return parcels.sumOf { it.shippingCost() }
}

fun main() {
    val parcels: List<Parcel> = listOf(
        Parcel("P1", 5.0),
        ExpressParcel("P2", 10.0),
        EconomyParcel("P3", 5.0)
    )

    println("Total shipping: ${totalShipping(parcels)}")
}
