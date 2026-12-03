package servando.contreras.composepokedex_contrerasjimenezservando.domain

import kotlinx.serialization.Serializable


@Serializable
data class Pokemon(
    val id: Int,
    val name: String,
    val number: Int,
    val type: String,
    val description: String,
    val height: Float,
    val weight: Float,
    val favorite: Boolean,
    val ability: String,
    val image: Int,
    var imageSQL: ByteArray? = null,
    var imageURL: String? = null
)