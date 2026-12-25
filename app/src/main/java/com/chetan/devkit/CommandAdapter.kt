package com.chetan.devkit

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.chetan.devkit.databinding.ItemCommandBinding

class CommandAdapter(
    private val items: List<Command>,
    private val favoriteIds: MutableSet<Int>,
    private val onFavoriteToggle: (Int) -> Unit
) : RecyclerView.Adapter<CommandAdapter.CommandViewHolder>() {

    inner class CommandViewHolder(val binding: ItemCommandBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommandViewHolder {
        val binding = ItemCommandBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CommandViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CommandViewHolder, position: Int) {
        val cmd = items[position]
        val b = holder.binding

        b.tvTitle.text = cmd.title
        b.tvCategory.text = "#${cmd.category}"
        b.tvDescription.text = cmd.description
        b.tvCommand.text = cmd.command

        val isFav = favoriteIds.contains(cmd.id)
        b.btnFav.setImageResource(
            if (isFav) R.drawable.ic_star_filled else R.drawable.ic_star_outline
        )

        b.btnFav.setOnClickListener {
            onFavoriteToggle(cmd.id)
        }

        b.btnCopy.setOnClickListener {
            val context = b.root.context
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("command", cmd.command))
            Toast.makeText(context, R.string.copied, Toast.LENGTH_SHORT).show()
        }

        b.root.setOnClickListener {
            val context = b.root.context
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("command", cmd.command))
            Toast.makeText(context, R.string.copied, Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = items.size
}
