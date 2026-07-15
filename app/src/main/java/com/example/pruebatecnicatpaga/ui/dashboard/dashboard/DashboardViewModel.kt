package com.example.pruebatecnicatpaga.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebatecnicatpaga.repository.UserRepository
import com.example.pruebatecnicatpaga.utils.DashboardState
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _dashboardState = MutableLiveData<DashboardState>()

    val dashboardState: LiveData<DashboardState>
        get() = _dashboardState

    fun loadUser() {

        _dashboardState.value = DashboardState.Loading

        viewModelScope.launch {

            try {

                val user = repository.getUser()

                _dashboardState.value =
                    DashboardState.Success(user)

            } catch (e: Exception) {

                _dashboardState.value =
                    DashboardState.Error(
                        "No fue posible cargar la información."
                    )

            }

        }

    }

}