package servando.contreras.composepokedex_contrerasjimenezservando.data.retrofit

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import servando.contreras.composepokedex_contrerasjimenezservando.dto.ListElementDTO
import servando.contreras.composepokedex_contrerasjimenezservando.dto.PokemonDTO

interface ApiService {
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") pokemonNumber: Int): Response<PokemonDTO>

    @GET("pokemon")
    suspend fun getPokemons(): Response<Array<ListElementDTO>>
}