package com.certistep.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.database.entity.UserProfileEntity
import com.certistep.core.model.DashboardSummary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository,
    private val userProfileDao: UserProfileDao
) : ViewModel() {

    val dashboard: StateFlow<DashboardSummary?> = homeRepository.observeDashboard()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    init {
        viewModelScope.launch {
            if (userProfileDao.getProfile() == null) {
                userProfileDao.upsert(UserProfileEntity(createdAt = System.currentTimeMillis()))
            }
        }
    }
}
