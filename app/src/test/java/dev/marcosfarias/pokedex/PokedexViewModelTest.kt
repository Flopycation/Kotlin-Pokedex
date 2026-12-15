package dev.marcosfarias.pokedex

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.MutableLiveData
import dev.marcosfarias.pokedex.database.dao.PokemonDAO
import dev.marcosfarias.pokedex.model.Pokemon
import dev.marcosfarias.pokedex.repository.PokemonService
import dev.marcosfarias.pokedex.ui.pokedex.PokedexViewModel
import io.mockk.*
import org.junit.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException

class PokedexViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val dao: PokemonDAO = mockk(relaxed = true)
    private val service: PokemonService = mockk(relaxed = true)
    private lateinit var viewModel: PokedexViewModel

    private val call = mockk<Call<List<Pokemon>>>(relaxed = true)

    @Before
    fun before() {
        every { service.get() } returns call
        viewModel = PokedexViewModel(dao, service)
    }

    @Test
    fun `GIVEN service WHEN call service THEN check if is called once at viewmodel initialization`() {
        verify(exactly = 1) { service.get() }
    }

    @Test
    fun `GIVEN mocked dao results WHEN get list of pokemons from view model THEN result as expected`() {
        // GIVEN
        val expected = listOf(
            Pokemon().apply { name = "Psyduck" },
            Pokemon().apply { name = "Onyx" }
        )
        every { dao.all() } returns MutableLiveData(expected)

        // WHEN
        val result = viewModel.getListPokemon()

        // THEN
        Assert.assertEquals(expected, result.value!!)
    }

    @Test
    fun `reload ignores clicks while already loading`() {
        viewModel.reload()

        verify(exactly = 1) { service.get() }
        Assert.assertEquals(PokedexViewModel.LoadState.LOADING, viewModel.loadState.value)
    }

    @Test
    fun `network failure exposes retry and preserves the cache source`() {
        val callback = slot<Callback<List<Pokemon>>>()
        verify { call.enqueue(capture(callback)) }
        callback.captured.onFailure(call, IOException("offline"))

        Assert.assertEquals(PokedexViewModel.LoadState.ERROR, viewModel.loadState.value)
        verify(exactly = 0) { dao.add(any()) }
        viewModel.reload()

        verify(exactly = 2) { service.get() }
        Assert.assertEquals(PokedexViewModel.LoadState.LOADING, viewModel.loadState.value)
    }

    @Test
    fun `empty response leaves loading without replacing cached data`() {
        val callback = slot<Callback<List<Pokemon>>>()
        verify { call.enqueue(capture(callback)) }
        callback.captured.onResponse(call, Response.success(emptyList()))

        Assert.assertEquals(PokedexViewModel.LoadState.ERROR, viewModel.loadState.value)
        verify(exactly = 0) { dao.add(any()) }
    }


    @Test
    fun `synchronous service failure leaves error and permits retry`() {
        every { service.get() } throws IllegalStateException("synthetic get")
        val recovering = PokedexViewModel(dao, service)
        Assert.assertEquals(PokedexViewModel.LoadState.ERROR, recovering.loadState.value)

        every { service.get() } returns call
        recovering.reload()
        Assert.assertEquals(PokedexViewModel.LoadState.LOADING, recovering.loadState.value)
    }

    @Test
    fun `synchronous enqueue failure leaves error and permits retry`() {
        every { call.enqueue(any()) } throws IllegalStateException("synthetic enqueue")
        val recovering = PokedexViewModel(dao, service)
        Assert.assertEquals(PokedexViewModel.LoadState.ERROR, recovering.loadState.value)

        every { call.enqueue(any()) } just Runs
        recovering.reload()
        Assert.assertEquals(PokedexViewModel.LoadState.LOADING, recovering.loadState.value)
    }

    companion object {
        @JvmStatic
        @AfterClass
        fun tearDown() {
            unmockkAll()
        }
    }
}
