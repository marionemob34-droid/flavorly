package com.jonathan.flavorly.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FlavorlyViewModel : ViewModel() {

    private val _favorites = MutableStateFlow<Set<Int>>(emptySet())
    val favorites: StateFlow<Set<Int>> = _favorites.asStateFlow()

    fun toggleFavorite(recipeId: Int) {
        val current = _favorites.value.toMutableSet()
        if (current.contains(recipeId)) current.remove(recipeId) else current.add(recipeId)
        _favorites.value = current
    }

    fun isFavorite(recipeId: Int): Boolean = _favorites.value.contains(recipeId)
}
