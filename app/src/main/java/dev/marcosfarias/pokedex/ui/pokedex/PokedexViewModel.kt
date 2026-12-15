package dev.marcosfarias.pokedex.ui.pokedex

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dev.marcosfarias.pokedex.database.dao.PokemonDAO
import dev.marcosfarias.pokedex.model.Pokemon
import dev.marcosfarias.pokedex.repository.PokemonService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.concurrent.thread

class PokedexViewModel(
    private val pokemonDAO: PokemonDAO,
    private val pokemonService: PokemonService
) : ViewModel() {

    enum class LoadState {
        LOADING, LOADED, ERROR
    }

    private val mutableLoadState = MutableLiveData<LoadState>()
    val loadState: LiveData<LoadState> = mutableLoadState

    init {
        reload()
    }

    fun reload() {
        // Mantiene una única carga activa aunque se pulse reintentar varias veces.
        if (mutableLoadState.value == LoadState.LOADING) return

        mutableLoadState.value = LoadState.LOADING
        try {
            pokemonService.get().enqueue(object : Callback<List<Pokemon>?> {
                override fun onResponse(
                    call: Call<List<Pokemon>?>?,
                    response: Response<List<Pokemon>?>?
                ) {
                    val pokemons = response?.takeIf { it.isSuccessful }?.body()
                    if (pokemons.isNullOrEmpty()) {
                        mutableLoadState.value = LoadState.ERROR
                        return
                    }

                    // Room conserva el catálogo local; la escritura se hace fuera del hilo de UI.
                    thread {
                        try {
                            pokemonDAO.add(pokemons)
                            mutableLoadState.postValue(LoadState.LOADED)
                        } catch (exception: Exception) {
                            mutableLoadState.postValue(LoadState.ERROR)
                        }
                    }
                }

                override fun onFailure(call: Call<List<Pokemon>?>?, t: Throwable?) {
                    mutableLoadState.value = LoadState.ERROR
                }
            })
        } catch (exception: Exception) {
            // Una excepción síncrona no debe dejar bloqueado el botón de reintento.
            mutableLoadState.value = LoadState.ERROR
        }
    }

    fun getListPokemon() = pokemonDAO.all()
}
