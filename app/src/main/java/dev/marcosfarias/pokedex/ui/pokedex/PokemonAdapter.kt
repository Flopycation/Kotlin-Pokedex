package dev.marcosfarias.pokedex.ui.pokedex

import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import dev.marcosfarias.pokedex.GlideApp
import dev.marcosfarias.pokedex.R
import dev.marcosfarias.pokedex.databinding.ItemPokemonBinding
import dev.marcosfarias.pokedex.model.Pokemon
import dev.marcosfarias.pokedex.utils.ImageLoadingListener
import dev.marcosfarias.pokedex.utils.PokemonColorUtil

class PokemonAdapter(
    list: List<Pokemon>,
    private val itemClickedListener: OnItemClickedListener? = null,
    private val imageLoadedListener: OnImageLoadedListener? = null
) : ListAdapter<Pokemon, PokemonAdapter.ViewHolder>(DIFF) {

    init {
        submitList(list.toList())
    }

    private companion object {
        val DIFF = object : DiffUtil.ItemCallback<Pokemon>() {
            override fun areItemsTheSame(oldItem: Pokemon, newItem: Pokemon): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Pokemon, newItem: Pokemon): Boolean =
                oldItem == newItem
        }
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val viewBinding = ItemPokemonBinding.bind(itemView)

        fun bindView(
            item: Pokemon,
            itemClickedListener: OnItemClickedListener?,
            imageLoadedListener: OnImageLoadedListener?
        ) {

            viewBinding.textViewName.text = item.name
            viewBinding.textViewID.text = item.id

            val color = PokemonColorUtil(itemView.context).getPokemonColor(item.typeofpokemon)
            viewBinding.relativeLayoutBackground.background.colorFilter =
                PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP)

            item.typeofpokemon?.getOrNull(0).let { firstType ->
                viewBinding.textViewType3.text = firstType
                viewBinding.textViewType3.isVisible = firstType != null
            }

            item.typeofpokemon?.getOrNull(1).let { secondType ->
                viewBinding.textViewType2.text = secondType
                viewBinding.textViewType2.isVisible = secondType != null
            }

            item.typeofpokemon?.getOrNull(2).let { thirdType ->
                viewBinding.textViewType1.text = thirdType
                viewBinding.textViewType1.isVisible = thirdType != null
            }

            GlideApp.with(itemView)
                .load(item.imageurl)
                .placeholder(android.R.color.transparent)
                .addListener(ImageLoadingListener {
                    imageLoadedListener?.invoke(item, viewBinding.imageView)
                })
                .into(viewBinding.imageView)

            viewBinding.imageView.transitionName = item.name
            itemView.setOnClickListener {
                itemClickedListener?.invoke(item, this)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pokemon, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bindView(item, itemClickedListener, imageLoadedListener)
    }

    override fun onViewRecycled(holder: ViewHolder) {
        GlideApp.with(holder.itemView).clear(holder.viewBinding.imageView)
        super.onViewRecycled(holder)
    }
}

typealias OnImageLoadedListener = (pokemon: Pokemon, imageView: ImageView) -> Unit

typealias OnItemClickedListener = (pokemon: Pokemon, viewHolder: PokemonAdapter.ViewHolder) -> Unit
