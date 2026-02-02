package com.example.mvvmlistdemo.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mvvmlistdemo.data.FakeRepository
import com.example.mvvmlistdemo.model.Product
import com.example.mvvmlistdemo.model.User

enum class ListFilter {
    ALL, USERS, PRODUCTS
}

data class MixedItem(
    val type: ListFilter,
    val title: String,
    val subtitle: String,
    val badge: String?,
    val color: Int
)

class MainViewModel(
    private val repository: FakeRepository = FakeRepository()
) : ViewModel() {

    private val _filter = MutableLiveData(ListFilter.ALL)
    val filter: LiveData<ListFilter> = _filter

    private val _items = MutableLiveData<List<MixedItem>>()
    val items: LiveData<List<MixedItem>> = _items

    init {
        refreshItems()
    }

    fun setFilter(filter: ListFilter) {
        if (_filter.value == filter) return
        _filter.value = filter
        refreshItems()
    }

    private fun refreshItems() {
        val users = repository.getUsers()
        val products = repository.getProducts()

        val combined = when (_filter.value) {
            ListFilter.USERS -> users.map { it.toMixed() }
            ListFilter.PRODUCTS -> products.map { it.toMixed() }
            else -> (users.map { it.toMixed() } + products.map { it.toMixed() })
        }

        _items.value = combined
    }

    private fun User.toMixed() = MixedItem(
        type = ListFilter.USERS,
        title = name,
        subtitle = role,
        badge = "USER",
        color = avatarColor
    )

    private fun Product.toMixed() = MixedItem(
        type = ListFilter.PRODUCTS,
        title = name,
        subtitle = category,
        badge = "$" + String.format("%.2f", price),
        color = accentColor
    )
}


