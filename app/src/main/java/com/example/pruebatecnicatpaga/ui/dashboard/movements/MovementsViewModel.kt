package com.example.pruebatecnicatpaga.ui.movements

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebatecnicatpaga.repository.UserRepository
import com.example.pruebatecnicatpaga.utils.MovementsState
import kotlinx.coroutines.launch

class MovementsViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _state = MutableLiveData<MovementsState>()

    val state: LiveData<MovementsState>
        get() = _state

    fun loadMovements() {

        _state.value = MovementsState.Loading

        viewModelScope.launch {

            try {

                val list = repository.getPosts()

                _state.value = MovementsState.Success(list)

            } catch (e: Exception) {

                _state.value =
                    MovementsState.Error(
                        "No fue posible obtener los movimientos."
                    )

            }

        }

    }

}