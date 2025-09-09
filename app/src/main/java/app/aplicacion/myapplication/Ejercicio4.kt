package app.aplicacion.myapplication


class Song(
    val title: String,         // Título de la canción
    val artist: String,        // Artista
    val releaseYear: Int,      // Año de publicación
    var playCount: Int         // Recuento de reproducciones (puede cambiar)
) {
    // Propiedad calculada para determinar si la canción es popular
    val isPopular: Boolean
        get() = playCount >= 1000

    // Método para imprimir la descripción de la canción
    fun printDescription() {
        println("$title, interpretada por $artist, se lanzó en $releaseYear")
    }
}

// Ejemplo de uso
fun main() {
    // Crear una instancia de Song
    val song1 = Song("Bohemian Rhapsody", "Queen", 1975, 5000)
    val song2 = Song("New Song", "New Artist", 2023, 500)

    // Imprimir descripciones
    song1.printDescription()
    song2.printDescription()

    // Verificar si son populares
    println("¿Es ${song1.title} popular? ${if (song1.isPopular) "Sí" else "No"}")
    println("¿Es ${song2.title} popular? ${if (song2.isPopular) "Sí" else "No"}")
}