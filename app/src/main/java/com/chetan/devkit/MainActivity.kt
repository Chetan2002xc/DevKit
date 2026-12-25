package com.chetan.devkit

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.chetan.devkit.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CommandAdapter

    private val allCommands = CommandRepository.commands
    private val favoriteIds = mutableSetOf<Int>()
    private var selectedCategory = "All"
    private var query = ""
    private var favOnly = false

    private val prefs by lazy {
        getSharedPreferences("devkit_prefs", Context.MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadFavorites()
        setupRecyclerView()
        setupSearch()
        setupFavFilter()
        buildCategoryChips()
        applyFilters()
    }

    private fun loadFavorites() {
        val saved = prefs.getStringSet("favorites", emptySet()) ?: emptySet()
        favoriteIds.clear()
        saved.forEach { it.toIntOrNull()?.let { id -> favoriteIds.add(id) } }
    }

    private fun saveFavorites() {
        prefs.edit().putStringSet("favorites", favoriteIds.map { it.toString() }.toSet()).apply()
    }

    private fun setupRecyclerView() {
        adapter = CommandAdapter(emptyList(), favoriteIds) { id ->
            if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
            saveFavorites()
            applyFilters()
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.setHasFixedSize(true)
    }

    private fun setupSearch() {
        binding.searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                query = s?.toString()?.trim()?.lowercase() ?: ""
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupFavFilter() {
        binding.favFilterBtn.setOnClickListener {
            favOnly = !favOnly
            binding.favFilterBtn.isSelected = favOnly
            binding.favFilterBtn.alpha = if (favOnly) 1f else 0.75f
            applyFilters()
        }
    }

    private fun buildCategoryChips() {
        binding.chipContainer.removeAllViews()
        CommandRepository.categories.forEach { cat ->
            val tv = TextView(this).apply {
                text = cat
                textSize = 12.5f
                setPadding(28, 12, 28, 12)
                setTextColor(getColor(R.color.text_primary))
                background = getDrawable(R.drawable.bg_chip)
                isSelected = cat == selectedCategory
                setOnClickListener {
                    selectedCategory = cat
                    for (i in 0 until binding.chipContainer.childCount) {
                        val child = binding.chipContainer.getChildAt(i) as TextView
                        child.isSelected = child.text.toString() == selectedCategory
                    }
                    applyFilters()
                }
            }
            val lp = android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT,
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { marginEnd = 8 }
            tv.layoutParams = lp
            binding.chipContainer.addView(tv)
        }
    }

    private fun applyFilters() {
        val filtered = allCommands.filter { cmd ->
            val catOk = selectedCategory == "All" || cmd.category == selectedCategory
            val favOk = !favOnly || favoriteIds.contains(cmd.id)
            val qOk = query.isEmpty() ||
                cmd.title.lowercase().contains(query) ||
                cmd.description.lowercase().contains(query) ||
                cmd.command.lowercase().contains(query) ||
                cmd.category.lowercase().contains(query)
            catOk && favOk && qOk
        }

        // Recreate adapter with filtered list cleanly
        adapter = CommandAdapter(filtered, favoriteIds) { id ->
            if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
            saveFavorites()
            applyFilters()
        }
        binding.recyclerView.adapter = adapter

        if (filtered.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyText.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyText.visibility = View.GONE
        }
    }
}
