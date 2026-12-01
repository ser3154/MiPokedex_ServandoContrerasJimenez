package servando.contreras.composepokedex_contrerasjimenezservando.dto

import kotlinx.serialization.Serializable

@Serializable
data class TypeDTO(
    val slot: Int, val type: ListElementDTO
)
