package com.gokulahealth.ui.reports

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.gokulahealth.data.entity.CattleEntity
import com.gokulahealth.data.repository.CattleRepository
import com.gokulahealth.data.repository.MilkRepository
import com.gokulahealth.data.repository.VaccineRepository
import com.gokulahealth.ui.components.*
import com.gokulahealth.ui.theme.*
import com.gokulahealth.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

data class CattleReport(
    val cattle: CattleEntity, val monthlyTotal: Float = 0f,
    val monthlyAvg: Float = 0f, val vaccineCompliance: Float = 0f
)

class ReportsViewModel(
    private val cattleRepo: CattleRepository,
    private val milkRepo: MilkRepository,
    private val vaccineRepo: VaccineRepository
) : ViewModel() {
    private val _reports = MutableStateFlow<List<CattleReport>>(emptyList())
    val reports: StateFlow<List<CattleReport>> = _reports.asStateFlow()
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init { loadReports() }

    private fun loadReports() {
        viewModelScope.launch {
            cattleRepo.getAllCattle().collect { cattleList ->
                val start = DateUtils.startOfMonth(); val end = DateUtils.endOfMonth()
                val reportList = cattleList.map { cattle ->
                    val total = milkRepo.getMonthlyTotal(cattle.id, start, end).first()
                    val avg = milkRepo.getMonthlyAverage(cattle.id, start, end).first()
                    val done = vaccineRepo.getCompletedVaccineCount(cattle.id, start, end).first()
                    val all = vaccineRepo.getTotalVaccineCount(cattle.id, start, end).first()
                    val compliance = if (all > 0) (done.toFloat() / all * 100) else 100f
                    CattleReport(cattle, total, avg, compliance)
                }
                _reports.value = reportList; _isLoading.value = false
            }
        }
    }

    class Factory(private val cr: CattleRepository, private val mr: MilkRepository, private val vr: VaccineRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = ReportsViewModel(cr, mr, vr) as T
    }
}

@Composable
fun ReportsScreen(viewModel: ReportsViewModel, milkPrice: Float) {
    val reports by viewModel.reports.collectAsStateWithLifecycle()
    val loading by viewModel.isLoading.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BackgroundDark, BackgroundDarkEnd)))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Reports", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold))
                    Text(DateUtils.formatMonthYear(System.currentTimeMillis()), style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
                LiquidGlassCircleButton(icon = Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF", onClick = { exportPdf(context, reports, milkPrice) }, iconTint = IceBlue)
            }
            Spacer(Modifier.height(16.dp))

            if (loading) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = IceBlue) }
            } else if (reports.isEmpty()) {
                EmptyStateView(Icons.Rounded.Assessment, "No Data", "Add cattle and milk entries to see reports")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    items(reports, key = { it.cattle.id }) { report ->
                        AnimatedEntryCard(index = reports.indexOf(report)) {
                            LiquidGlassCard {
                                Text(report.cattle.name, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                                Text("Tag: ${report.cattle.earTagId}", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                                Spacer(Modifier.height(12.dp))
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    MiniStat("Total Milk", "%.1f L".format(report.monthlyTotal), HealthGreen)
                                    MiniStat("Avg/Day", "%.1f L".format(report.monthlyAvg), IceBlue)
                                    MiniStat("Vaccines", "%.0f%%".format(report.vaccineCompliance), if (report.vaccineCompliance >= 80) StatusDone else StatusOverdue)
                                    MiniStat("Income", "₹%.0f".format(report.monthlyTotal * milkPrice), AlertAmber)
                                }
                            }
                        }
                    }
                    item { Spacer(Modifier.height(80.dp)) }
                }
            }
        }
    }
}

@Composable
private fun MiniStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.labelMedium, color = color)
        Text(label, style = MaterialTheme.typography.bodySmall, color = TextTertiary)
    }
}

private fun exportPdf(context: Context, reports: List<CattleReport>, price: Float) {
    try {
        val doc = PdfDocument()
        val info = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = doc.startPage(info)
        val canvas = page.canvas
        val paint = Paint().apply { textSize = 14f; color = android.graphics.Color.BLACK }
        val titlePaint = Paint().apply { textSize = 20f; isFakeBoldText = true; color = android.graphics.Color.BLACK }
        var y = 40f
        canvas.drawText("Gokula-Health Monthly Report", 40f, y, titlePaint); y += 30f
        canvas.drawText(DateUtils.formatMonthYear(System.currentTimeMillis()), 40f, y, paint); y += 40f
        for (r in reports) {
            canvas.drawText("${r.cattle.name} (${r.cattle.earTagId})", 40f, y, paint.apply { isFakeBoldText = true }); y += 20f
            paint.isFakeBoldText = false
            canvas.drawText("Total Milk: %.1f L | Avg: %.1f L/day".format(r.monthlyTotal, r.monthlyAvg), 60f, y, paint); y += 18f
            canvas.drawText("Vaccine Compliance: %.0f%% | Income: ₹%.0f".format(r.vaccineCompliance, r.monthlyTotal * price), 60f, y, paint); y += 28f
            if (y > 780) break
        }
        doc.finishPage(page)
        val file = File(context.getExternalFilesDir(null), "GokulaHealth_Report_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { doc.writeTo(it) }
        doc.close()
        Toast.makeText(context, "PDF saved: ${file.name}", Toast.LENGTH_LONG).show()
    } catch (e: Exception) {
        Toast.makeText(context, "Export failed: ${e.message}", Toast.LENGTH_SHORT).show()
    }
}
