package com.gokulahealth.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "cattle",
    indices = [Index(value = ["ear_tag_id"], unique = true)]
)
data class CattleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "ear_tag_id")
    val earTagId: String,

    val name: String,

    val breed: String,

    val dob: Long,

    @ColumnInfo(name = "weight_kg")
    val weightKg: Float,

    @ColumnInfo(name = "photo_path")
    val photoPath: String? = null,

    @ColumnInfo(name = "last_heat_date")
    val lastHeatDate: Long? = null,

    @ColumnInfo(name = "last_calving_date")
    val lastCalvingDate: Long? = null,

    @ColumnInfo(name = "purchase_date")
    val purchaseDate: Long? = null,

    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis()
)
