package com.gokulahealth.util

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {

    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val shortDateFormat = SimpleDateFormat("dd/MM", Locale.getDefault())
    private val monthYearFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())

    fun todayEpoch(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun yesterdayEpoch(): Long {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun startOfMonth(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun endOfMonth(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        return cal.timeInMillis
    }

    fun daysAgoEpoch(days: Int): Long {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -days)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun formatDate(epochMs: Long): String = dateFormat.format(Date(epochMs))

    fun formatShortDate(epochMs: Long): String = shortDateFormat.format(Date(epochMs))

    fun formatMonthYear(epochMs: Long): String = monthYearFormat.format(Date(epochMs))

    fun epochToCalendar(epochMs: Long): Calendar {
        val cal = Calendar.getInstance()
        cal.timeInMillis = epochMs
        return cal
    }

    fun ageFromDob(dobEpoch: Long): String {
        val now = Calendar.getInstance()
        val dob = Calendar.getInstance().apply { timeInMillis = dobEpoch }
        var years = now.get(Calendar.YEAR) - dob.get(Calendar.YEAR)
        var months = now.get(Calendar.MONTH) - dob.get(Calendar.MONTH)
        if (months < 0) {
            years--
            months += 12
        }
        return when {
            years > 0 -> "${years}y ${months}m"
            months > 0 -> "${months}m"
            else -> "< 1m"
        }
    }

    fun nextHeatDate(lastHeatEpoch: Long): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = lastHeatEpoch
        cal.add(Calendar.DAY_OF_YEAR, 21)
        return cal.timeInMillis
    }

    fun nextCalvingDate(lastCalvingEpoch: Long): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = lastCalvingEpoch
        cal.add(Calendar.DAY_OF_YEAR, 283) // ~9.3 months gestation for cattle
        return cal.timeInMillis
    }

    fun isWithinDays(targetEpoch: Long, days: Int): Boolean {
        val now = System.currentTimeMillis()
        val diff = targetEpoch - now
        return diff in 0..(days.toLong() * 24 * 60 * 60 * 1000)
    }

    fun stripTime(epochMs: Long): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = epochMs
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }
}
