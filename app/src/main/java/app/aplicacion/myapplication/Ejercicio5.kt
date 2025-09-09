package app.aplicacion.myapplication


fun main() {
    val amanda = Persona(nombre = "Amanda", edad = 33, pasatiempo = "jugar tenis", referente = null)
    val atiqah = Persona(nombre = "Atiqah", edad = 28, pasatiempo = "escalar", referente = amanda)

    amanda.mostrarPerfil()
    atiqah.mostrarPerfil()
}

class Persona(val nombre: String, val edad: Int, val pasatiempo: String, val referente: Persona?) {
    fun mostrarPerfil() {
        println("Nombre: $nombre")
        println("Edad: $edad")
        println("Le gusta $pasatiempo.")
        if (referente == null) {
            println("No tiene un referente.")
        } else {
            println("Tiene un referente llamado ${referente.nombre}, que le gusta ${referente.pasatiempo}.")
        }
    }
}