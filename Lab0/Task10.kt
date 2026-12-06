open class Ticket(val code: String, val basePrice: Int) {
    init {
        require(code.isNotBlank())
        require(basePrice >= 0)
    }

    open fun price(): Int = basePrice
}

class AdultTicket(code: String, basePrice: Int) :
    Ticket(code, basePrice)

class ChildTicket(
    code: String,
    basePrice: Int,
    val guardianCode: String
) : Ticket(code, basePrice) {
    override fun price() = super.price() / 2
}

class VipTicket(
    code: String,
    basePrice: Int,
    val loungeAccess: Boolean
) : Ticket(code, basePrice) {
    override fun price() =
        super.price() + if (loungeAccess) 50 else 20
}

fun checkout(tickets: List<Ticket>): Int {
    return tickets.sumOf { it.price() }
}

fun childGuardianCodes(tickets: List<Ticket>): List<String> {
    val codes = mutableListOf<String>()

    for (ticket in tickets) {
        if (ticket is ChildTicket) {
            codes.add(ticket.guardianCode)
        }
    }

    return codes
}

fun main() {
    val tickets: List<Ticket> = listOf(
        AdultTicket("A1", 50),
        ChildTicket("C1", 40, "G-1"),
        VipTicket("V1", 80, true),
        ChildTicket("C2", 60, "G-9")
    )

    println("total=${checkout(tickets)}")
    println("guardians=${childGuardianCodes(tickets).joinToString(", ")}")
}
