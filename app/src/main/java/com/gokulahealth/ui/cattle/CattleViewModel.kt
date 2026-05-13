package com.gokulahealth.ui.cattle

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.data.repository.CattleRepository
import com.gokulahealth.util.ImageUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class CattleListState(val cattle: List<CattleEntity> = emptyList(), val isLoading: Boolean = true)
data class CattleFormState(
    val name: String = "", val earTagId: String = "", val breed: String = "",
    val dobEpoch: Long? = null, val weightKg: String = "", val purchaseDateEpoch: Long? = null,
    val photoUri: Uri? = null, val savedPhotoPath: String? = null,
    val earTagError: String? = null, val nameError: String? = null,
    val breedError: String? = null, val dobError: String? = null,
    val isSaving: Boolean = false, val savedSuccessfully: Boolean = false
)

class CattleViewModel(private val repo: CattleRepository) : ViewModel() {
    private val _listState = MutableStateFlow(CattleListState())
    val listState: StateFlow<CattleListState> = _listState.asStateFlow()
    private val _formState = MutableStateFlow(CattleFormState())
    val formState: StateFlow<CattleFormState> = _formState.asStateFlow()
    private val _detail = MutableStateFlow<CattleEntity?>(null)
    val detail: StateFlow<CattleEntity?> = _detail.asStateFlow()

    init { viewModelScope.launch { repo.getAllCattle().collect { _listState.value = CattleListState(it, false) } } }

    fun loadDetail(id: Int) { viewModelScope.launch { repo.getCattleById(id).collect { _detail.value = it } } }

    fun updateForm(s: CattleFormState) { _formState.value = s }

    fun resetForm() { _formState.value = CattleFormState() }

    fun saveCattle(context: Context) {
        val f = _formState.value

        // Validate all required fields with user feedback
        var hasError = false
        var updated = f

        if (f.name.isBlank()) {
            updated = updated.copy(nameError = "Name is required")
            hasError = true
        }
        if (f.earTagId.isBlank()) {
            updated = updated.copy(earTagError = "Ear Tag ID is required")
            hasError = true
        }
        if (f.breed.isBlank()) {
            updated = updated.copy(breedError = "Select a breed")
            hasError = true
        }
        if (f.dobEpoch == null) {
            updated = updated.copy(dobError = "Date of birth is required")
            hasError = true
        }

        if (hasError) {
            _formState.value = updated
            return
        }

        _formState.value = f.copy(isSaving = true)
        viewModelScope.launch {
            if (!repo.isEarTagUnique(f.earTagId)) {
                _formState.value = f.copy(earTagError = "Ear Tag ID already exists", isSaving = false)
                return@launch
            }
            // Save image off the main thread
            val photoPath = withContext(Dispatchers.IO) {
                f.photoUri?.let { ImageUtils.saveImageFromUri(context, it) }
            }
            repo.insertCattle(CattleEntity(
                earTagId = f.earTagId, name = f.name, breed = f.breed,
                dob = f.dobEpoch!!, weightKg = f.weightKg.toFloatOrNull() ?: 0f,
                photoPath = photoPath, purchaseDate = f.purchaseDateEpoch
            ))
            _formState.value = CattleFormState(savedSuccessfully = true)
        }
    }

    fun updateHeatDate(cattleId: Int, heatDate: Long) {
        viewModelScope.launch {
            repo.getCattleByIdOnce(cattleId)?.let { repo.updateCattle(it.copy(lastHeatDate = heatDate)) }
        }
    }

    fun updateCalvingDate(cattleId: Int, calvingDate: Long) {
        viewModelScope.launch {
            repo.getCattleByIdOnce(cattleId)?.let { repo.updateCattle(it.copy(lastCalvingDate = calvingDate)) }
        }
    }

    fun deleteCattle(cattle: CattleEntity) { viewModelScope.launch { repo.deleteCattle(cattle) } }

    class Factory(private val repo: CattleRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = CattleViewModel(repo) as T
    }
}
