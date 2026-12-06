open class Assessment(val title: String, val maxPoints: Int) {
    init {
        require(title.isNotBlank())
        require(maxPoints > 0)
    }

    open fun scoreTowardGrade(raw: Int): Double {
        return raw.coerceIn(0, maxPoints).toDouble() / maxPoints
    }
}

class Quiz(
    title: String,
    maxPoints: Int,
    val penaltyIfLate: Double
) : Assessment(title, maxPoints) {
    init {
        require(penaltyIfLate in 0.0..0.5)
    }

    override fun scoreTowardGrade(raw: Int): Double {
        return super.scoreTowardGrade(raw) * (1.0 - penaltyIfLate)
    }
}

class Project(
    title: String,
    maxPoints: Int,
    val bonusCap: Double
) : Assessment(title, maxPoints) {
    init {
        require(bonusCap.isFinite() && bonusCap >= 0)
    }

    override fun scoreTowardGrade(raw: Int): Double {
        val base = super.scoreTowardGrade(raw)

        // Add extra points without exceeding the bonus cap.
        val bonus = ((raw.toDouble() - maxPoints) / maxPoints)
            .coerceIn(0.0, bonusCap)

        return base + bonus
    }
}

fun main() {
    val assessments: List<Assessment> = listOf(
        Quiz("Kotlin Quiz", 100, 0.1),
        Project("Final Project", 100, 0.2)
    )

    for (assessment in assessments) {
        println("${assessment.title}: ${assessment.scoreTowardGrade(120)}")
    }
}
