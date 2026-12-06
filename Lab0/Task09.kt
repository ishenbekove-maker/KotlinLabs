open class Notification(private val payload: String) {
    protected fun body(): String = payload
    open fun render(): String = body()
}

class EmailNotification(
    payload: String,
    val to: String
) : Notification(payload) {
    override fun render() = "Email to $to: ${body()}"
}

class SmsNotification(
    payload: String,
    val phone: String
) : Notification(payload) {
    override fun render() = "SMS to $phone: ${body()}"
}

fun sendAll(items: List<Notification>) {
    for (item in items) {
        println(item.render())
    }
}

fun main() {
    val items: List<Notification> = listOf(
        EmailNotification("Hello", "student@example.com"),
        SmsNotification("Welcome", "+996700000000")
    )

    sendAll(items)
}
