package servando.contreras.composepokedex_contrerasjimenezservando.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SpriteDTO(
    @SerialName("front_default")  val front: String?,
    @SerialName("back_default") val back : String?
)
