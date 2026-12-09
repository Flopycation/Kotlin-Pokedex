package dev.marcosfarias.pokedex.ui.pokedex

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.FragmentNavigatorExtras
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.leinardi.android.speeddial.SpeedDialView
import dev.marcosfarias.pokedex.R
import dev.marcosfarias.pokedex.databinding.FragmentPokedexBinding
import dev.marcosfarias.pokedex.ui.generation.GenerationFragment
import dev.marcosfarias.pokedex.ui.search.SearchFragment
import dev.marcosfarias.pokedex.utils.PokemonColorUtil
import org.koin.androidx.viewmodel.ext.android.viewModel

class PokedexFragment : Fragment() {

    private val pokedexViewModel: PokedexViewModel by viewModel()
    private var viewBinding: FragmentPokedexBinding? = null
    private var selectedPokemonId: String? = null
    private var hasCachedPokemon = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        if (selectedPokemonId != null) {
            postponeEnterTransition()
        }

        return inflater.inflate(R.layout.fragment_pokedex, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        activity?.window?.statusBarColor =
            PokemonColorUtil(view.context).convertColor(R.color.background)

        viewBinding = FragmentPokedexBinding.bind(view)
        hasCachedPokemon = false

        val layoutManager = GridLayoutManager(context, 2)
        viewBinding?.recyclerView?.layoutManager = layoutManager

        pokedexViewModel.getListPokemon().observe(viewLifecycleOwner, Observer { pokemons ->
            viewBinding?.recyclerView?.adapter = PokemonAdapter(
                list = pokemons,
                itemClickedListener = { pokemon, viewHolder ->
                    selectedPokemonId = pokemon.id

                    val extras = FragmentNavigatorExtras(
                        viewHolder.itemView to viewHolder.viewBinding.imageView.transitionName
                    )

                    val bundle = bundleOf(
                        "id" to pokemon.id,
                        "name" to pokemon.name
                    )

                    findNavController()
                        .navigate(
                            R.id.action_navigation_pokedex_to_navigation_dashboard,
                            bundle,
                            null,
//                            extras
                        )
                },
                imageLoadedListener = { pokemon, _ ->
                    if (pokemon.id == selectedPokemonId) {
                        startPostponedEnterTransition()
                    }
                })
            hasCachedPokemon = pokemons.isNotEmpty()
            renderLoadState()
        })

        pokedexViewModel.loadState.observe(viewLifecycleOwner) {
            renderLoadState()
        }
        viewBinding?.retryButton?.setOnClickListener {
            pokedexViewModel.reload()
        }

        val speedDialView = viewBinding?.speedDial
        speedDialView?.inflate(R.menu.menu_pokedex)
        speedDialView?.setOnActionSelectedListener(SpeedDialView.OnActionSelectedListener { actionItem ->
            when (actionItem.id) {
                R.id.menuAllGen -> {
                    showAllGen()
                    speedDialView.close()
                    return@OnActionSelectedListener true
                }
                R.id.menuSearch -> {
                    showSearch()
                    speedDialView.close()
                    return@OnActionSelectedListener true
                }
                else -> {
                    speedDialView.close()
                    return@OnActionSelectedListener true
                }
            }
        })
    }

    private fun renderLoadState() {
        val binding = viewBinding ?: return
        val state = pokedexViewModel.loadState.value
        // Un fallo de actualización no invalida los datos que ya están en pantalla.
        binding.progressBar.isVisible = !hasCachedPokemon && state == PokedexViewModel.LoadState.LOADING
        if (state == PokedexViewModel.LoadState.ERROR) {
            binding.loadErrorMessage.setText(
                if (hasCachedPokemon) R.string.pokedex_refresh_error else R.string.pokedex_load_error
            )
            binding.loadError.isVisible = true
        } else {
            binding.loadError.isVisible = false
        }
    }

    private fun showAllGen() {
        val dialog = GenerationFragment()
        dialog.show(childFragmentManager, "")
    }

    private fun showSearch() {
        val dialog = SearchFragment()
        dialog.show(childFragmentManager, "")
    }

    override fun onDestroyView() {
        viewBinding = null
        super.onDestroyView()
    }
}
