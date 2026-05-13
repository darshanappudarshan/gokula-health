package com.gokulahealth.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vaccines",
    foreignKeys = [
        ForeignKey(
            entity = CattleEntity::class,
            parentColumns = ["id"],
            childColumns = ["cattle_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["cattle_id"])]
)
data class VaccineEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "cattle_id")
    val cattleId: Int,

    @ColumnInfo(name = "vaccine_name")
    val vaccineName: String,

    @ColumnInfo(name = "last_given_date")
    val lastGivenDate: Long,

    @ColumnInfo(name = "next_due_date")
    val nextDueDate: Long,

    @ColumnInfo(name = "is_completed")
    val isCompleted: Boolean = false,

    val notes: String = "",

    @ColumnInfo(name = "alarm_request_code")
    val alarmRequestCode: Int = 0
)
