package dev.marcosfarias.pokedex.ui.pokedex

import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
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
import dev.marcosfarias.pokedex.model.Pokemon
import dev.marcosfarias.pokedex.utils.PokemonColorUtil
import org.koin.androidx.viewmodel.ext.android.viewModel

class PokedexFragment : Fragment() {

    private val pokedexViewModel: PokedexViewModel by viewModel()
    private var viewBinding: FragmentPokedexBinding? = null
    private var selectedPokemonId: String? = null
    private var hasCachedPokemon = false
    private var catalog: List<Pokemon> = emptyList()
    private var query = ""
    private var generation = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        query = savedInstanceState?.getString("catalog_query").orEmpty()
        generation = savedInstanceState?.getInt("catalog_generation") ?: 0
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("catalog_query", query)
        outState.putInt("catalog_generation", generation)
    }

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
            catalog = pokemons
            hasCachedPokemon = pokemons.isNotEmpty()
            renderCatalog()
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

    private fun renderCatalog() {
        val binding = viewBinding ?: return
        val filtered = catalog.filter { CatalogFilter.matches(it.id, it.name, query, generation) }
        binding.catalogTitle.text = if (query.isBlank() && generation == 0) {
            getString(R.string.app_name)
        } else {
            getString(R.string.catalog_count, filtered.size)
        }
        binding.catalogEmpty.isVisible = hasCachedPokemon && filtered.isEmpty()
        viewBinding?.recyclerView?.adapter = PokemonAdapter(
            list = filtered,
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
        val labels = arrayOf(
            getString(R.string.catalog_all_generations),
            getString(R.string.generation_item_1),
            getString(R.string.generation_item_2),
            getString(R.string.generation_item_3),
            getString(R.string.generation_item_4),
            getString(R.string.generation_item_5),
            getString(R.string.generation_item_6),
            getString(R.string.generation_item_7),
            getString(R.string.generation_item_8)
        )
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.generation)
            .setSingleChoiceItems(labels, generation) { dialog, which ->
                generation = which
                renderCatalog()
                dialog.dismiss()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    private fun showSearch() {
        val input = EditText(requireContext()).apply {
            hint = getString(R.string.catalog_search_hint)
            inputType = InputType.TYPE_CLASS_TEXT
            setSingleLine(true)
            setText(query)
        }
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.catalog_search_hint)
            .setView(input)
            .setPositiveButton(R.string.catalog_apply) { _, _ ->
                query = input.text.toString()
                renderCatalog()
            }
            .setNeutralButton(R.string.catalog_clear) { _, _ ->
                query = ""
                renderCatalog()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    override fun onDestroyView() {
        viewBinding = null
        super.onDestroyView()
    }
}
