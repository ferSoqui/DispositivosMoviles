package com.example.moviles.api

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher

class DogViewModel: ViewModel() {
    var url by mutableStateOf("")
    private set

    fun traerUrlImagen(){
        val api = API()
        viewModelScope.launch {
            withContext(Dispatchers.IO){
                url = api.getImgenAleatoria()
            }
        }

    }
    fun fatchImagesList(){
        val api = API(
          //  viewModelScope.launch {
               // withContext(Dispatchers.IO)
          //  }
        )
    }
}