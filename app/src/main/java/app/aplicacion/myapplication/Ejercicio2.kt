package app.aplicacion.myapplication


fun main() {
    val child = 5
    val adult = 28
    val senior = 87
    val isMonday = true

    println("\n" +
            "El precio de la entrada de cine para una persona mayor de $child is $${ticketPrice(child, isMonday)}.")
    println("\n" +
            "El precio de la entrada de cine para una persona mayor de $adult is $${ticketPrice(adult, isMonday)}.")
    println("\n" +
            "El precio de la entrada de cine para una persona mayor de $senior is $${ticketPrice(senior, isMonday)}.")
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {
    return when {
        age < 0 || age > 100 -> 0
        age <= 12 -> 5
        age <= 60 -> if (isMonday) 25 else 30
        else -> 20
    }
}