package com.example.counterapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel


class CounterViewModel() : ViewModel(){
    private val repository: CounterRepository = CounterRepository()
    private var _count = mutableStateOf(repository.getCounter().count)
    val count : MutableState<Int> = _count

    fun increment(){
        repository.incrementCounter()
        _count.value = repository.getCounter().count
    }

    fun decrement(){
        repository.decrementCounter()
        _count.value = repository.getCounter().count
    }
}