package com.example.eventplanner.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventplanner.data.Event
import com.example.eventplanner.data.EventRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class EventListViewModel (
    private val repository : EventRepository
) : ViewModel() {

    var allEvents by mutableStateOf(
        repository.getUpcoming(System.currentTimeMillis())
    )
        private set

    fun deleteEvent(event: Event) {
        viewModelScope.launch {
            repository.deleteEvent(event)
        }
    }
    fun refreshEvents() {
        allEvents = repository.getUpcoming(System.currentTimeMillis())
    }
}
fun eventListViewModelFactory(repository: EventRepository) =
    viewModelFactory {
        initializer {
            EventListViewModel(repository = repository)
        }
    }