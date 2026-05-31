package com.krishiprasar.ui.admin

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.krishiprasar.data.repository.AdminRepository
import kotlinx.coroutines.launch

class AdminLoginViewModel : ViewModel() {
    private val repository = AdminRepository()
    private val _state = MutableLiveData<Result<Unit>>()
    val state: LiveData<Result<Unit>> = _state

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = runCatching { repository.login(email, password) }
        }
    }
}
