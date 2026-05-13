package com.gokulahealth.ui.vaccine

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.data.entity.VaccineEntity
import com.gokulahealth.data.repository.CattleRepository
import com.gokulahealth.data.repository.VaccineRepository
import com.gokulahealth.util.Constants
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar

data class VaccineUiState(
    val vaccines: List<VaccineWithCattle> = emptyList(),
    val cattle: List<CattleEntity> = emptyList(),
    val isLoading: Boolean = true
)

data class VaccineWithCattle(val vaccine: VaccineEntity, val cattleName: String)

data class VaccineFormState(
    val selectedCattleId: Int? = null,
    val vaccineName: String = "",
    val lastGivenDate: Long? = null,
    val nextDueDate: Long? = null,
    val notes: String = "",
    val isSaving: Boolean = false,
    val savedOk: Boolean = false,
    // Validation errors
    val cattleError: String? = null,
    val vaccineNameError: String? = null,
    val lastGivenError: String? = null,
    val nextDueError: String? = null
)

class VaccineViewModel(
    private val vaccineRepo: VaccineRepository,
    private val cattleRepo: CattleRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(VaccineUiState())
    val uiState: StateFlow<VaccineUiState> = _uiState.asStateFlow()
    private val _formState = MutableStateFlow(VaccineFormState())
    val formState: StateFlow<VaccineFormState> = _formState.asStateFlow()

    init {
        viewModelScope.launch {
            cattleRepo.getAllCattle().collect { _uiState.update { s -> s.copy(cattle = it) } }
        }
        viewModelScope.launch {
            vaccineRepo.getAllVaccines().collect { vaccines ->
                val withNames = vaccines.map { v ->
                    val c = cattleRepo.getCattleByIdOnce(v.cattleId)
                    VaccineWithCattle(v, c?.name ?: "Unknown")
                }
                _uiState.update { it.copy(vaccines = withNames, isLoading = false) }
            }
        }
    }

    fun updateForm(s: VaccineFormState) { _formState.value = s }

    fun resetForm() { _formState.value = VaccineFormState() }

    fun autoSuggestNextDate(vaccineName: String, lastGiven: Long): Long {
        val days = Constants.VACCINE_INTERVALS[vaccineName] ?: 180
        val cal = Calendar.getInstance().apply { timeInMillis = lastGiven; add(Calendar.DAY_OF_YEAR, days) }
        return cal.timeInMillis
    }

    fun saveVaccine(onScheduleAlarm: (Int, Long, String, String, Int) -> Unit) {
        val f = _formState.value

        // Validate all required fields
        var hasError = false
        var updated = f

        if (f.selectedCattleId == null) {
            updated = updated.copy(cattleError = "Select a cattle")
            hasError = true
        }
        if (f.vaccineName.isBlank()) {
            updated = updated.copy(vaccineNameError = "Select a vaccine")
            hasError = true
        }
        if (f.lastGivenDate == null) {
            updated = updated.copy(lastGivenError = "Last given date is required")
            hasError = true
        }
        if (f.nextDueDate == null) {
            updated = updated.copy(nextDueError = "Next due date is required")
            hasError = true
        }

        if (hasError) {
            _formState.value = updated
            return
        }

        _formState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            val code = (System.currentTimeMillis() % Int.MAX_VALUE).toInt()
            val vaccine = VaccineEntity(
                cattleId = f.selectedCattleId!!, vaccineName = f.vaccineName,
                lastGivenDate = f.lastGivenDate!!, nextDueDate = f.nextDueDate!!,
                notes = f.notes, alarmRequestCode = code
            )
            vaccineRepo.insertVaccine(vaccine)
            val cattle = cattleRepo.getCattleByIdOnce(f.selectedCattleId)
            onScheduleAlarm(code, f.nextDueDate, cattle?.name ?: "", f.vaccineName, f.selectedCattleId)
            _formState.value = VaccineFormState(savedOk = true)
        }
    }

    fun markCompleted(vaccine: VaccineEntity) {
        viewModelScope.launch { vaccineRepo.updateVaccine(vaccine.copy(isCompleted = true)) }
    }

    fun deleteVaccine(vaccine: VaccineEntity) {
        viewModelScope.launch { vaccineRepo.deleteVaccine(vaccine) }
    }

    class Factory(private val vr: VaccineRepository, private val cr: CattleRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = VaccineViewModel(vr, cr) as T
    }
}
