package com.example.certamen2

import androidx.compose.foundation.Image
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SharedViewModel : ViewModel() {

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count
    var bandera = false

    fun increment() {
        if(_count.value < 10) {
            _count.value++
            bandera = false
        } else if(_count.value == 10) {
            bandera = true
        }
    }

    fun reset() {
        _count.value = 0
    }
}

