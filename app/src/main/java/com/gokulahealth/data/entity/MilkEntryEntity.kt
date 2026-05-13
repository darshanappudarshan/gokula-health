package com.gokulahealth.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "milk_entries",
    foreignKeys = [
        ForeignKey(
            entity = CattleEntity::class,
            parentColumns = ["id"],
            childColumns = ["cattle_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["cattle_id", "date"], unique = true)]
)
data class MilkEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "cattle_id")
    val cattleId: Int,

    val date: Long,

    @ColumnInfo(name = "morning_liters")
    val morningLiters: Float,

    @ColumnInfo(name = "evening_liters")
    val eveningLiters: Float,

    @ColumnInfo(name = "total_liters")
    val totalLiters: Float = morningLiters + eveningLiters
)
