package borbon.ariel.practicaCompose1_borbonAriel.model

import borbon.ariel.practicaCompose1_borbonAriel.R

data class Film(
    val id: Int,
    val title: String,
    val description: String,
    val imageRes: Int = 0
)

val sampleFilms = listOf(
    Film(id = 1, title = "John Wick 1", description = "Exasesino legendario busca brutal venganza contra criminales rusos que mataron a su perro, último recuerdo de su esposa.", imageRes = R.drawable.johnwick1),
    Film(id = 2, title = "John Wick 2", description = "Obligado por una deuda de sangre, John regresa al mundo criminal y enfrenta asesinos internacionales en Roma.", imageRes = R.drawable.johnwick2),
    Film(id = 3, title = "John Wick 3", description = "Con una recompensa enorme por su cabeza, John lucha por sobrevivir mientras todo el inframundo lo persigue.", imageRes = R.drawable.johnwick3),
    Film(id = 4, title = "John Wick 4", description = "John busca derrotar a la Alta Mesa enfrentando poderosos enemigos en duelos mortales alrededor del mundo.", imageRes = R.drawable.johnwick4),
    Film(id = 5, title = "John Wick: Ballerina", description = "Asesina busca venganza por su familia dentro del violento universo criminal de John Wick.", imageRes = R.drawable.ballerina),
    Film(id = 6, title = "Five Nights at Freddy's", description = "Mike Schmidt, un joven con problemas, acepta un trabajo como guardia nocturno en el abandonado Freddy Fazbear's Pizza", imageRes = R.drawable.fnaf1),
    Film(id = 7, title = "Five Nights at Freddy's 2", description = "Situada dos años después, la historia continúa con Mike y Abby intentando recuperar la normalidad.", imageRes = R.drawable.fnaf2)
)