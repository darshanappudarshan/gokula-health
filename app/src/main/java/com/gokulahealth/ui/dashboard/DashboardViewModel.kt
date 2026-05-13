package com.gokulahealth.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.data.entity.VaccineEntity
import com.gokulahealth.data.repository.CattleRepository
import com.gokulahealth.data.repository.MilkRepository
import com.gokulahealth.data.repository.VaccineRepository
import com.gokulahealth.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class DashboardUiState(
    val cattleCount: Int = 0,
    val todayMilkYield: Float = 0f,
    val yesterdayMilkYield: Float = 0f,
    val nextVaccine: VaccineEntity? = null,
    val nextVaccineCattleName: String = "",
    val heatCycleCattle: List<CattleEntity> = emptyList(),
    val isLoading: Boolean = true
)

class DashboardViewModel(
    private val cattleRepo: CattleRepository,
    private val milkRepo: MilkRepository,
    private val vaccineRepo: VaccineRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    private fun loadDashboard() {
        val today = DateUtils.todayEpoch()
        val yesterday = DateUtils.yesterdayEpoch()
        val now = System.currentTimeMillis()
        val threeDaysLater = now + (3L * 24 * 60 * 60 * 1000)

        viewModelScope.launch {
            combine(
                cattleRepo.getCattleCount(),
                milkRepo.getTotalYieldForDate(today),
                milkRepo.getYesterdayTotalYield(yesterday),
                vaccineRepo.getNextUpcomingVaccine(today),
                cattleRepo.getCattleInHeatWindow(now, threeDaysLater)
            ) { count, todayYield, yesterdayYield, vaccine, heatCattle ->
                DashboardUiState(
                    cattleCount = count,
                    todayMilkYield = todayYield,
                    yesterdayMilkYield = yesterdayYield,
                    nextVaccine = vaccine,
                    heatCycleCattle = heatCattle,
                    isLoading = false
                )
            }.collect { state ->
                // Fetch cattle name for next vaccine
                val updatedState = if (state.nextVaccine != null) {
                    val cattle = cattleRepo.getCattleByIdOnce(state.nextVaccine.cattleId)
                    state.copy(nextVaccineCattleName = cattle?.name ?: "Unknown")
                } else state
                _uiState.value = updatedState
            }
        }
    }

    class Factory(
        private val cattleRepo: CattleRepository,
        private val milkRepo: MilkRepository,
        private val vaccineRepo: VaccineRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DashboardViewModel(cattleRepo, milkRepo, vaccineRepo) as T
        }
    }
}
