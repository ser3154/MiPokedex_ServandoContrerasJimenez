package servando.contreras.composepokedex_contrerasjimenezservando.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AbilityDTO(@SerialName("is_hidden") val isHidden: Boolean,
                      val slot: Int,
                      val ability: ListElementDTO
)
