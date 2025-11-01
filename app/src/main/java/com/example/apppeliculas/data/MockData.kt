package com.example.apppeliculas.data

import com.example.apppeliculas.model.Genre
import com.example.apppeliculas.model.Movie

object MockData {

    private const val IMG_BASE_URL = "https://image.tmdb.org/t/p/w500"

    fun getGenres(): List<Genre> {
        return listOf(
            Genre("Acción", getMoviesForGenre("Acción")),
            Genre("Ciencia Ficción", getMoviesForGenre("Ciencia Ficción")),
            Genre("Animación", getMoviesForGenre("Animación")),
            Genre("Comedia", getMoviesForGenre("Comedia")),
            Genre("Drama", getMoviesForGenre("Drama")),
            Genre("Terror", getMoviesForGenre("Terror")),
            Genre("Fantasía", getMoviesForGenre("Fantasía")),
            Genre("Romance", getMoviesForGenre("Romance")),
            Genre("Suspenso", getMoviesForGenre("Suspenso")),
            Genre("Misterio", getMoviesForGenre("Misterio")),
            Genre("Aventura", getMoviesForGenre("Aventura")),
            Genre("Crimen", getMoviesForGenre("Crimen")),
            Genre("Documental", getMoviesForGenre("Documental")),
            Genre("Familia", getMoviesForGenre("Familia")),
            Genre("Historia", getMoviesForGenre("Historia")),
            Genre("Música", getMoviesForGenre("Música")),
            Genre("Guerra", getMoviesForGenre("Guerra")),
            Genre("Western", getMoviesForGenre("Western")),
            Genre("Musical", getMoviesForGenre("Musical")),
            Genre("Deporte", getMoviesForGenre("Deporte"))
        )
    }

    fun getMoviesForGenre(genre: String): List<Movie> {
        return when (genre) {
            "Acción" -> listOf(
                Movie("John Wick 4", "$IMG_BASE_URL/vlyP2C3IEK1DPK3wSgCALBqfZ85.jpg"),
                Movie("Mad Max: Furia en el Camino", "$IMG_BASE_URL/1n2S9hZp1iHETbINhknTzI2eExf.jpg"),
                Movie("El Origen (Inception)", "$IMG_BASE_URL/hLtxBf6s4SgPYTzJpJj5l56GZJ3.jpg"),
                Movie("Duro de Matar", "$IMG_BASE_URL/iA7NchvVUKNBXVn9IclqD1lCtc8.jpg"),
                Movie("Misión: Imposible - Sentencia Mortal", "$IMG_BASE_URL/vJYfLqrLY28vTllQeY8d5pW1i6J.jpg")
            )
            "Ciencia Ficción" -> listOf(
                Movie("Dune: Parte Dos", "$IMG_BASE_URL/pXzTdaCl82gTfEA92gK4ktp31iO.jpg"),
                Movie("Blade Runner 2049", "$IMG_BASE_URL/wloNlUAAoUf5nknKBXpEM1ewb6n.jpg"),
                Movie("Interestelar", "$IMG_BASE_URL/qhgVqVjSj2kSJk1xU40T7fUl1A.jpg"),
                Movie("Matrix", "$IMG_BASE_URL/f89JAYs18S5agB8TZll2S0dOaM.jpg"),
                Movie("Alien: El Octavo Pasajero", "$IMG_BASE_URL/8c15PVOQe3dduzJkIYp8qjYpZaW.jpg")
            )
            "Animación" -> listOf(
                Movie("Spider-Man: A Través del Spider-Verso", "$IMG_BASE_URL/gA2tcfM0qEKnKNn7n3zQ9x7iAA.jpg"),
                Movie("El Viaje de Chihiro", "$IMG_BASE_URL/2PMh29n02fzdgQwx0JTBcIXrMvT.jpg"),
                Movie("El Rey León (1994)", "$IMG_BASE_URL/a6fs35wwc1NqSDR3BvWcnh16gvi.jpg"),
                Movie("WALL·E", "$IMG_BASE_URL/fK0w0kYkH3Pq0kL0b1s0bW2a1q0.jpg"),
                Movie("Kimi no Na wa. (Your Name.)", "$IMG_BASE_URL/rIU2xFQ2rYQn3t3rJsm5qHNjEjr.jpg")
            )

            "Comedia" -> listOf(
                Movie("Supercool", "$IMG_BASE_URL/ek8oQRi3oigkK52aYgK8sZ8kO9p.jpg"),
                Movie("Zombies Party (Shaun of the Dead)", "$IMG_BASE_URL/8OF2gGqvyc5i5h7yTq3TqPndk0.jpg"),
                Movie("Relatos Salvajes", "$IMG_BASE_URL/4uD8s48gNtM0n0Jz6F1gnQv2hLh.jpg"),
                Movie("¿Qué pasó ayer? (The Hangover)", "$IMG_BASE_URL/5aW2oDafPlgPwv1H2s9u8eS3gQe.jpg"),
                Movie("Una guerra de película", "$IMG_BASE_URL/bIu2iS2WnYl5dYxWE3EfYm6W6S.jpg")
            )
            "Drama" -> listOf(
                Movie("Sueños de fuga", "$IMG_BASE_URL/tQtG6bXYEty9qmTAfms431eK6s8.jpg"),
                Movie("El Padrino", "$IMG_BASE_URL/3bhkrj58Vtu7enYsRolD1fZdja1.jpg"),
                Movie("Parásitos", "$IMG_BASE_URL/bYirHNlRITGua0j25Nn5gHnHb3l.jpg"),
                Movie("Forrest Gump", "$IMG_BASE_URL/cIT6fCJf0cEa93a4NlFfainO5dM.jpg"),
                Movie("Oppenheimer", "$IMG_BASE_URL/9i6ADcOI7R1oQ9g1QcYAvYn10m.jpg")
            )
            "Terror" -> listOf(
                Movie("El Resplandor", "$IMG_BASE_URL/eQ4jLwXexlbKkW34YFmHqGvGv5S.jpg"),
                Movie("¡Huye! (Get Out)", "$IMG_BASE_URL/aSSFF1LHdMvSj0x4DqgO5sT3r7C.jpg"),
                Movie("El legado del diablo (Hereditary)", "$IMG_BASE_URL/lBvjE5Ks1qaQkzoXRyRDbLXDQ2T.jpg"),
                Movie("El Conjuro", "$IMG_BASE_URL/rS4nZcQe8dKAXfOEJxxZAiA7GKK.jpg"),
                Movie("El Exorcista", "$IMG_BASE_URL/4ucDG1LqhAYhTIEvYY2uUh2XmJ.jpg")
            )
            "Fantasía" -> listOf(
                Movie("El Señor de los Anillos: La Comunidad del Anillo", "$IMG_BASE_URL/z4x4Pg9Gzqs3jK0KqvzujUhQWn.jpg"),
                Movie("El laberinto del fauno", "$IMG_BASE_URL/lwIxS0pgSYbNHgOa9vMvB3B8L0H.jpg"),
                Movie("Harry Potter y la piedra filosofal", "$IMG_BASE_URL/pYOK2yOF3sK8QnNkWj0x61QfXjG.jpg"),
                Movie("El gran pez (Big Fish)", "$IMG_BASE_URL/k5tFjck0vFfVb0Q1v8HkXdb31D.jpg"),
                Movie("Stardust: El misterio de la estrella", "$IMG_BASE_URL/k5b7s9gcGsS2wsvhZNo6x1yPjYL.jpg")
            )
            "Romance" -> listOf(
                Movie("Titanic", "$IMG_BASE_URL/nFpPfxrNPYnC36GqLfwE3sE21sD.jpg"),
                Movie("La La Land: Una historia de amor", "$IMG_BASE_URL/mQ0rO9tXNaBPh7wPXHhXNfSTnTh.jpg"),
                Movie("Orgullo y Prejuicio", "$IMG_BASE_URL/rL3h3fJ5iF8r4OumxKOiU5Q0Wp0.jpg"),
                Movie("Eterno resplandor de una mente sin recuerdos", "$IMG_BASE_URL/mBDls0B2jLuO01nBfOFQp2Q2v57.jpg"),
                Movie("Antes del amanecer", "$IMG_BASE_URL/sCDXAY8PYHMf9RsHe8iYEB9GgYQ.jpg")
            )
            "Suspenso" -> listOf(
                Movie("Se7en: Los siete pecados capitales", "$IMG_BASE_URL/xN98uEAUOsvEcBEO02tD01C0iW.jpg"),
                Movie("El silencio de los inocentes", "$IMG_BASE_URL/uS9m8f6vzvfN81DR21jCg0QcE0u.jpg"),
                Movie("Perdida (Gone Girl)", "$IMG_BASE_URL/1j3YAvaSQjNt5S28Z3sS1XjT8a.jpg"),
                Movie("Un lugar en silencio", "$IMG_BASE_URL/nAU74GmlGFq3tff6x5B2vAXlD3w.jpg"),
                Movie("Zodiac", "$IMG_BASE_URL/z8KOhv0XCFMvql41aC38EAKL7m7.jpg")
            )
            "Misterio" -> listOf(
                Movie("Puñales por la espalda (Knives Out)", "$IMG_BASE_URL/cZZs0P11vPbeuCU18g1NEdwU43C.jpg"),
                Movie("Memento", "$IMG_BASE_URL/pCi1Ee1GmKWeoU4o3g0m1efXbba.jpg"),
                Movie("Los sospechosos de siempre", "$IMG_BASE_URL/jGuJZgYyLfsxTjC9S2iKCWcSkM.jpg"),
                Movie("Intriga (Prisoners)", "$IMG_BASE_URL/z2HkU8J1jOMLJbWf2DPo1wjy53u.jpg"),
                Movie("Oldboy: Días de venganza", "$IMG_BASE_URL/lE284p3yt3M92n1YQRmJgcdo8Yf.jpg")
            )
            "Aventura" -> listOf(
                Movie("Indiana Jones: En busca del arca perdida", "$IMG_BASE_URL/p0TRcHUyWJz8S1L0wPYAov2iVq.jpg"),
                Movie("Jurassic Park", "$IMG_BASE_URL/oU7xwPkucWCjcxeQ3NOW6qHtf9q.jpg"),
                Movie("Volver al Futuro", "$IMG_BASE_URL/wAdUTaXzDAf278d9t2HjQ1Qf6w.jpg"),
                Movie("Jumanji: En la selva", "$IMG_BASE_URL/pGvOJZbzP6xYyFGjvPSdM5zV3E.jpg"),
                Movie("Gladiador", "$IMG_BASE_URL/rQP1YbnTuPLQW3hcaP5MBuQ3tjd.jpg")
            )
            "Crimen" -> listOf(
                Movie("Pulp Fiction (Tiempos violentos)", "$IMG_BASE_URL/9p10J9Xp7SFe2NJ9g9e0LPXUun0.jpg"),
                Movie("Buenos Muchachos", "$IMG_BASE_URL/nMnfyyWvPM2xBIr9zTwvHaEy3jE.jpg"),
                Movie("El Caballero de la Noche", "$IMG_BASE_URL/82rCRkltceSmrT32sUNYLCaTMmN.jpg"),
                Movie("Joker", "$IMG_BASE_URL/udDclJoHhNz3KXeQxk4YGadEVB.jpg"),
                Movie("El Padrino: Parte II", "$IMG_BASE_URL/uDAlddwHvhGBFBffm9iQ51c3NGT.jpg")
            )
            "Documental" -> listOf(
                Movie("Planeta Tierra II", "$IMG_BASE_URL/v7iHNFMNdGfKde2G3x2i8a3I6X.jpg"),
                Movie("Man on Wire", "$IMG_BASE_URL/n0QZIZpfYpQW34P03q5kP6B3mS.jpg"),
                Movie("Searching for Sugar Man", "$IMG_BASE_URL/lE8LdJ98bA9jGvumfL3SgY7rO0L.jpg"),
                Movie("Free Solo", "$IMG_BASE_URL/u1jWiGjDdQY0s64iXY2DxqM48m.jpg"),
                Movie("Icarus", "$IMG_BASE_URL/rGgV1zicYQRfDrsQ2XfDghL1nVm.jpg")
            )
            "Familia" -> listOf(
                Movie("E.T., el extraterrestre", "$IMG_BASE_URL/rYXmYtOdFfK8XmQkYJ6NfFFVMi.jpg"),
                Movie("Los Increíbles", "$IMG_BASE_URL/d6oWxlgc2V1bF5b2D2G6gEouqma.jpg"),
                Movie("Buscando a Nemo", "$IMG_BASE_URL/v8cLY8nLCbL3YnYr1PcyX9PjT0K.jpg"),
                Movie("Toy Story", "$IMG_BASE_URL/uMZqKhT4UPM4PIymbNBw64oJc4D.jpg"),
                Movie("Coco", "$IMG_BASE_URL/6O0IbpS2aS90LBnL6zElGk6iI8.jpg")
            )
            "Historia" -> listOf(
                Movie("La Lista de Schindler", "$IMG_BASE_URL/y22i0eie71L7W2nN7Y1Yv4Yg0j.jpg"),
                Movie("Corazón Valiente", "$IMG_BASE_URL/1qTNMIIs2SXVdCPx0CCr9OaNnxx.jpg"),
                Movie("1917", "$IMG_BASE_URL/4AUPHdBk2TlDGrC24wR5wK7gQaS.jpg"),
                Movie("La tumba de las luciérnagas", "$IMG_BASE_URL/rA1yvWg2fO0oE2VAxHWsD6sb92E.jpg"),
                Movie("El Pianista", "$IMG_BASE_URL/mzuDPGtuKGER1N3xFjCmtkRkG1Q.jpg")
            )
            "Música" -> listOf(
                Movie("Whiplash: Música y Obsesión", "$IMG_BASE_URL/gMjD50tXbheP3kC3fomkK0aDBN.jpg"),
                Movie("Bohemian Rhapsody", "$IMG_BASE_URL/lHu1wtNq3k7NxdWeC9qaB2VWARP.jpg"),
                Movie("Nace una estrella", "$IMG_BASE_URL/iQEyq2Qv8tIJpQaDumN7hbmYhMb.jpg"),
                Movie("Amadeus", "$IMG_BASE_URL/7s2Knk3wH4WnKCVFvtpPj6g8tWx.jpg"),
                Movie("Casi Famosos", "$IMG_BASE_URL/rS6daA9UTyB2bFrK2gpfbuoKA6t.jpg")
            )
            "Guerra" -> listOf(
                Movie("Salvar al soldado Ryan", "$IMG_BASE_URL/1E0tVSOUhhtn9yfLwFzHUZxLMW.jpg"),
                Movie("Apocalypse Now", "$IMG_BASE_URL/j3sEtX3jE6S8wDYSK0F80s9iPYm.jpg"),
                Movie("Cara de Guerra (Full Metal Jacket)", "$IMG_BASE_URL/oEfpqQk3q7sBi61YvE0NMLUo8w.jpg"),
                Movie("Hasta el último hombre", "$IMG_BASE_URL/zgrhQ7LHzRCmqaZRUqIjAv2pWpq.jpg"),
                Movie("Bastardos sin gloria", "$IMG_BASE_URL/x1y8efRAPg9sV3p63jG4iYofbO1.jpg")
            )
            "Western" -> listOf(
                Movie("El bueno, el malo y el feo", "$IMG_BASE_URL/eoCz2rpQmY2nAY4Q9D2C3s6S331.jpg"),
                Movie("Érase una vez en el Oeste", "$IMG_BASE_URL/sYVGwt5G8zcxT9m4STG1sKyx2lE.jpg"),
                Movie("Los Imperdonables", "$IMG_BASE_URL/rEyln0KFWjcYjzoT0pCgMY2ltAh.jpg"),
                Movie("Django sin cadenas", "$IMG_BASE_URL/vF2y1ALNn3pRXQR5fDLRyJBLb9C.jpg"),
                Movie("Tombstone", "$IMG_BASE_URL/uI4l5QDUv67t0tADp0m9gUzA3m.jpg")
            )
            "Musical" -> listOf(
                Movie("Cantando bajo la lluvia", "$IMG_BASE_URL/cCrYf9t2lSXBm3v9j9c8NQDmOQb.jpg"),
                Movie("La Novicia Rebelde", "$IMG_BASE_URL/lR99tcHOCN5mBZI4mKq7xXKz6y3.jpg"),
                Movie("Amor sin barreras (West Side Story 1961)", "$IMG_BASE_URL/yUqzvIHQ2sRrJgRHmG4Ccmqf0e.jpg"),
                Movie("Moulin Rouge!", "$IMG_BASE_URL/bNURgWbS41iWDPqK8hXyHAFgSit.jpg"),
                Movie("El gran showman", "$IMG_BASE_URL/iLdaCS2K0fQGTEc9D7kS5mcBvG.jpg")
            )
            "Deporte" -> listOf(
                Movie("Rocky", "$IMG_BASE_URL/p8eZp0mE4KqH8bMuw1GstNn7pM.jpg"),
                Movie("Toro Salvaje", "$IMG_BASE_URL/5ERyqgMHGy31d6uMrXnBAO6NqQ.jpg"),
                Movie("Contra lo imposible (Ford v Ferrari)", "$IMG_BASE_URL/gLZYbpGA7sKNQ1QIuMwJ0nCQiP.jpg"),
                Movie("El juego de la fortuna (Moneyball)", "$IMG_BASE_URL/nFYDb3E4nKsf9qX1C9jAc6pZzRs.jpg"),
                Movie("Rush: Pasión y gloria", "$IMG_BASE_URL/nUjAyAdK8Gnm71p7S9IqgDcfn4b.jpg")
            )

            else -> getPlaceholderMovies(genre)
        }
    }

    private fun getPlaceholderMovies(genre: String): List<Movie> {
        return listOf(
            Movie("Película 1 de $genre", "https://picsum.photos/seed/${genre}1/200/300"),
            Movie("Película 2 de $genre", "https://picsum.photos/seed/${genre}2/200/300"),
            Movie("Película 3 de $genre", "https://picsum.photos/seed/${genre}3/200/300"),
            Movie("Película 4 de $genre", "https://picsum.photos/seed/${genre}4/200/300"),
            Movie("Película 5 de $genre", "https://picsum.photos/seed/${genre}5/200/300")
        )
    }
}