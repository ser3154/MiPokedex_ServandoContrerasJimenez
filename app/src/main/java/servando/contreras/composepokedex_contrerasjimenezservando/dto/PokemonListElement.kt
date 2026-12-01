package servando.contreras.composepokedex_contrerasjimenezservando.dto

import kotlinx.serialization.Serializable

@Serializable
data class ListElementDTO(
    val name: String,
    val url: String
)