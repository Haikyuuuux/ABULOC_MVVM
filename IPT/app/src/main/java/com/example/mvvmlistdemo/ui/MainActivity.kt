package com.example.mvvmlistdemo.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvvmlistdemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: MixedListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecycler()
        setupChips()
        observeViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = ""
    }

    private fun setupRecycler() {
        adapter = MixedListAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupChips() {
        binding.chipAll.setOnClickListener { viewModel.setFilter(ListFilter.ALL) }
        binding.chipUsers.setOnClickListener { viewModel.setFilter(ListFilter.USERS) }
        binding.chipProducts.setOnClickListener { viewModel.setFilter(ListFilter.PRODUCTS) }
    }

    private fun observeViewModel() {
        viewModel.filter.observe(this) { filter ->
            binding.chipAll.isChecked = filter == ListFilter.ALL
            binding.chipUsers.isChecked = filter == ListFilter.USERS
            binding.chipProducts.isChecked = filter == ListFilter.PRODUCTS
        }

        viewModel.items.observe(this) { items ->
            adapter.submitList(items)
            binding.emptyState.isVisible = items.isEmpty()
        }
    }
}


