package com.example.moviles.corrutinas

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.Thread.sleep

class StudentsView: ViewModel() {

    var winner by mutableStateOf(value = "")

    fun getWiner(){
        viewModelScope.launch {
            winner = ""
            withContext(Dispatchers.IO){
                sleep(5000)
                winner = "Juan Perez Perez"
            }
        }
    }
}