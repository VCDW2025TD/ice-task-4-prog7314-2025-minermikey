package com.example.memestream

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class FeedViewModel(private val repository: MemeRepository) : ViewModel() {

    private val _trendingMemes = MutableLiveData<ApiResponse>()
    val trendingMemes: LiveData<ApiResponse> get() = _trendingMemes

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> get() = _errorMessage

    fun fetchTrendingMemes(limit: Int) {
        viewModelScope.launch {
            try {
                val response = repository.getTrendingMemes(limit)
                _trendingMemes.postValue(response)
            } catch (e: Exception) {
                _errorMessage.postValue("Failed to load memes: ${e.message}")
            }
        }
    }
}

data class ApiResponse(
    val data: List<GifData>
)
