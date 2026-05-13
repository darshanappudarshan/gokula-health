package com.gokulahealth.ui.milk

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.data.entity.MilkEntryEntity
import com.gokulahealth.data.repository.CattleRepository
import com.gokulahealth.data.repository.MilkRepository
import com.gokulahealth.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class MilkUiState(
    val cattle: List<CattleEntity> = emptyList(),
    val selectedCattleId: Int? = null,
    val morningLiters: String = "",
    val eveningLiters: String = "",
    val selectedDate: Long = DateUtils.todayEpoch(),
    val chartEntries: List<MilkEntryEntity> = emptyList(),
    val monthlyAverage: Float = 0f,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val existingEntry: MilkEntryEntity? = null
)

class MilkViewModel(
    private val milkRepo: MilkRepository,
    private val cattleRepo: CattleRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(MilkUiState())
    val uiState: StateFlow<MilkUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            cattleRepo.getAllCattle().collect { cattle ->
                _uiState.update { it.copy(cattle = cattle) }
                if (cattle.isNotEmpty() && _uiState.value.selectedCattleId == null) {
                    selectCattle(cattle.first().id)
                }
            }
        }
    }

    fun selectCattle(cattleId: Int) {
        _uiState.update { it.copy(selectedCattleId = cattleId, saveSuccess = false) }
        loadChartData(cattleId)
        loadExistingEntry(cattleId, _uiState.value.selectedDate)
    }

    fun updateDate(date: Long) {
        _uiState.update { it.copy(selectedDate = date, saveSuccess = false) }
        _uiState.value.selectedCattleId?.let { loadExistingEntry(it, date) }
    }

    fun updateMorning(v: String) { _uiState.update { it.copy(morningLiters = v, saveSuccess = false) } }
    fun updateEvening(v: String) { _uiState.update { it.copy(eveningLiters = v, saveSuccess = false) } }

    private fun loadChartData(cattleId: Int) {
        val end = DateUtils.todayEpoch() + 86400000L
        val start = DateUtils.daysAgoEpoch(30)
        viewModelScope.launch {
            milkRepo.getEntriesForRange(cattleId, start, end).collect { entries ->
                _uiState.update { it.copy(chartEntries = entries) }
            }
        }
        viewModelScope.launch {
            milkRepo.getMonthlyAverage(cattleId, DateUtils.startOfMonth(), DateUtils.endOfMonth()).collect { avg ->
                _uiState.update { it.copy(monthlyAverage = avg) }
            }
        }
    }

    private fun loadExistingEntry(cattleId: Int, date: Long) {
        viewModelScope.launch {
            val entry = milkRepo.getEntryForDate(cattleId, date)
            _uiState.update {
                it.copy(
                    existingEntry = entry,
                    morningLiters = entry?.morningLiters?.toString() ?: "",
                    eveningLiters = entry?.eveningLiters?.toString() ?: ""
                )
            }
        }
    }

    fun saveMilkEntry() {
        val s = _uiState.value
        val cattleId = s.selectedCattleId ?: return
        val morning = s.morningLiters.toFloatOrNull() ?: 0f
        val evening = s.eveningLiters.toFloatOrNull() ?: 0f
        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            val entry = MilkEntryEntity(
                id = s.existingEntry?.id ?: 0,
                cattleId = cattleId, date = s.selectedDate,
                morningLiters = morning, eveningLiters = evening,
                totalLiters = morning + evening
            )
            milkRepo.insertEntry(entry)
            _uiState.update { it.copy(isSaving = false, saveSuccess = true) }
            loadChartData(cattleId)
        }
    }

    fun deleteEntry(entry: MilkEntryEntity) {
        viewModelScope.launch {
            milkRepo.deleteEntry(entry)
            _uiState.update { it.copy(existingEntry = null, morningLiters = "", eveningLiters = "", saveSuccess = false) }
            _uiState.value.selectedCattleId?.let { loadChartData(it) }
        }
    }

    class Factory(private val milkRepo: MilkRepository, private val cattleRepo: CattleRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = MilkViewModel(milkRepo, cattleRepo) as T
    }
}
