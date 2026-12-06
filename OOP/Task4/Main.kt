
open class Employee(
    val name: String,
    val baseSalary: Int
) {
    init {
        require(name.isNotBlank())
        require(baseSalary >= 0)
    }

    open fun pay(): Int = baseSalary

    open fun describe(): String = "$name: ${pay()}"
}

class Accountant(
    name: String,
    baseSalary: Int,
    val bonusPercent: Int
) : Employee(name, baseSalary) {

    init {
        require(bonusPercent in 0..100)
    }

    override fun pay(): Int {
        return super.pay() + super.pay() * bonusPercent / 100
    }

    override fun describe(): String {
        return "Accountant ${super.describe()}"
    }
}

class Intern(
    name: String,
    baseSalary: Int,
    val mentor: String
) : Employee(name, baseSalary) {

    init {
        require(mentor.isNotBlank())
    }

    override fun pay(): Int {
        return super.pay() / 2
    }

    override fun describe(): String {
        return "Intern ${super.describe()}, mentor: $mentor"
    }
}

fun main() {
    val employees: List<Employee> = listOf(
        Employee("Erkin", 50000),
        Accountant("Aibek", 60000, 20),
        Intern("Azamat", 30000, "Erkin")
    )

    for (employee in employees) {
        println(employee.describe())
    }

    val total = employees.sumOf { it.pay() }

    println("Total payroll: $total")
}
