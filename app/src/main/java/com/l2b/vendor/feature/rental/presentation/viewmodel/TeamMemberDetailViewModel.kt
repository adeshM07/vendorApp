package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.TeamMemberDetailMockData
import com.l2b.vendor.feature.rental.presentation.state.TeamMemberDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class TeamMemberDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val memberId: String = savedStateHandle.get<String>("memberId").orEmpty()

    private val _uiState = MutableStateFlow(buildUiState(memberId))
    val uiState: StateFlow<TeamMemberDetailUiState> = _uiState.asStateFlow()

    private fun buildUiState(id: String): TeamMemberDetailUiState {
        val detail = TeamMemberDetailMockData.detailFor(id) ?: return TeamMemberDetailUiState(
            isLoading = false,
            notFound = true,
        )
        return TeamMemberDetailUiState(
            displayName = detail.displayName,
            phone = detail.phone,
            kyc = detail.kyc,
            bank = detail.bank,
            skillAssignments = detail.skillAssignments,
            isLoading = false,
            notFound = false,
        )
    }
}
