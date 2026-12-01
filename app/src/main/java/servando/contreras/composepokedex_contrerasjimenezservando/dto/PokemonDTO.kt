package servando.contreras.composepokedex_contrerasjimenezservando.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class PokemonDTO (
    @SerialName ("id") val number: Int,
    val name: String,
    val height: Float,
    val weight: Float,
    val type: Array<TypeDTO>,
    val ability: Array<AbilityDTO>,
    @SerialName("sprite") val image: SpriteDTO

    )