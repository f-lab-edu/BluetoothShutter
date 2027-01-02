package com.apbley.btshutter.feature.devicelist

import kotlinx.collections.immutable.ImmutableList

sealed interface DeviceListUiState {
    data object Loading : DeviceListUiState
    data object Empty : DeviceListUiState
    data class Success(val devices: ImmutableList<String>) : DeviceListUiState
}