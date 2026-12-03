package servando.contreras.composepokedex_contrerasjimenezservando.viewModel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import servando.contreras.composepokedex_contrerasjimenezservando.R
import servando.contreras.composepokedex_contrerasjimenezservando.data.CompanionDataStore
import servando.contreras.composepokedex_contrerasjimenezservando.data.pokemonList
import servando.contreras.composepokedex_contrerasjimenezservando.data.retrofit.RetrofitClient
import servando.contreras.composepokedex_contrerasjimenezservando.domain.Pokemon
import servando.contreras.composepokedex_contrerasjimenezservando.dto.AbilityDTO
import servando.contreras.composepokedex_contrerasjimenezservando.dto.TypeDTO

data class PokemonDetailUiState(
    val pokemon: Pokemon? = null,
    val previous: Pokemon? = null,
    val next: Pokemon? = null,
    val isCompanion: Boolean = false
)

class PokemonDetailViewModel(
    private val companionDataStore: CompanionDataStore,
    private val pokemonNumber: Int
) : ViewModel() {

    private val api = RetrofitClient.apiService
    var responseStatus by mutableStateOf("")
        private set

    var pokemonDetail by mutableStateOf<Pokemon?>(null)
        private set

    init {
        fetchPokemon()
    }

    fun fetchPokemon(){
        viewModelScope.launch {
            try {
                val response = api.getPokemon(pokemonNumber = pokemonNumber)
                if (response.isSuccessful){
                    val pokemonDTO = response.body()

                    val pokemon = Pokemon(
                        id = -1,
                        name = pokemonDTO?.name ?: "",
                        number = pokemonDTO?.number ?: -1,
                        type = toStringType(pokemonDTO?.type),
                        description = "Descripcion no disponible",
                        height = pokemonDTO?.height?: -0f,
                        weight = pokemonDTO?.weight?: -0f,
                        favorite = false,
                        ability = toStringAbility(pokemonDTO?.ability),
                        image = R.drawable.wtp,
                        imageURL = pokemonDTO?.image?.front
                    )

                    pokemonDetail = pokemon

                    responseStatus = ""

                }else{
                    responseStatus = "Hubo un error en la respuesta ${response.code()}"
                }
            }catch (e: Exception){
                responseStatus = "Error de red: ${e.message}"
                e.message?.let { Log.e("PETICION PÓKEMON", it) }

            }
        }
    }

    fun toStringType(types: Array<TypeDTO>?): String{
        var type = ""
        if (types != null){
            for (t: TypeDTO in types) {
                type += t.type.name + "/"
            }
            type.dropLast(1)
        }



        return type
    }

    fun toStringAbility(abilities: Array<AbilityDTO>?): String{
        var ability = ""

        if (abilities !=null){
            for(a: AbilityDTO in abilities){
                ability += a.ability.name + ","
            }
            ability.dropLast(2)
        }
        return ability
    }

    private val _message = Channel<String>(Channel.BUFFERED)
    val message = _message.receiveAsFlow()

    val uiState: StateFlow<PokemonDetailUiState> = companionDataStore.pokemonCompany()
        .map { companion -> buildState(companion.number) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = buildState(-1)
        )

    private fun buildState(companionNumber: Int): PokemonDetailUiState {
        val index = pokemonList.indexOfFirst { it.number == pokemonNumber }
        if (index == -1) return PokemonDetailUiState()
        return PokemonDetailUiState(
            pokemon = pokemonList[index],
            previous = pokemonList.getOrNull(index - 1),
            next = pokemonList.getOrNull(index + 1),
            isCompanion = pokemonNumber == companionNumber
        )
    }

    fun selectCompanion() {
        val pokemon = uiState.value.pokemon ?: return
        viewModelScope.launch {
            companionDataStore.saveCompanion(
                pokemon.copy(companionSince = System.currentTimeMillis())
            )
            _message.send("Compañero seleccionado")
        }
    }

    companion object {
        fun provideFactory(context: Context, pokemonNumber: Int): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    PokemonDetailViewModel(CompanionDataStore(context), pokemonNumber)
                }
            }
    }
}