package app.aplicacion.myapplication


fun main() {
    val morningNotification = 51
    val eveningNotification = 135
    printNotificationSummary(morningNotification)
    printNotificationSummary(eveningNotification)
}

fun printNotificationSummary(numberOfMessages: Int) {
    val message = if (numberOfMessages < 100) {
        "Tienes $numberOfMessages notificaciones."
    } else {
        "Tienes 99+ notificaciones."
    }
    println(message)
}