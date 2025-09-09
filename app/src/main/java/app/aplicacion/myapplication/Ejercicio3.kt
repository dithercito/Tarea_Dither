package app.aplicacion.myapplication

fun main() {

    val medicionInicial1 = 27.0
    val unidadInicial1 = "Celsius"
    val formulaConversion1: (Double) -> Double = { it * 9 / 5 + 32 }
    printFinalTemperature(medicionInicial1, unidadInicial1, formulaConversion1)


    val medicionInicial2 = 350.0
    val unidadInicial2 = "Kelvin"
    val formulaConversion2: (Double) -> Double = { it - 273.15 }
    printFinalTemperature(medicionInicial2, unidadInicial2, formulaConversion2)

    val medicionInicial3 = 10.0
    val unidadInicial3 = "Fahrenheit"
    val formulaConversion3: (Double) -> Double = { (it + 459.67) * 5 / 9 }
    printFinalTemperature(medicionInicial3, unidadInicial3, formulaConversion3)
}

fun printFinalTemperature(
    medicionInicial: Double,
    unidadInicial: String,
    formulaConversion: (Double) -> Double
) {
    val medicionFinal = String.format("%.2f", formulaConversion(medicionInicial)) // dos decimales
    println("$medicionInicial grados $unidadInicial son $medicionFinal grados ${if (unidadInicial == "Celsius") "Fahrenheit" else if (unidadInicial == "Kelvin") "Celsius" else "Kelvin"}.")
}