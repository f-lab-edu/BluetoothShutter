package com.apbley.btshutter.feature.devicelist

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class DeviceListViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow<DeviceListUiState>(
        DeviceListUiState.Success(
            devices = persistentListOf("phone1", "phone2", "phone3")
        )
    )
    val uiState: StateFlow<DeviceListUiState> = _uiState.asStateFlow()
}