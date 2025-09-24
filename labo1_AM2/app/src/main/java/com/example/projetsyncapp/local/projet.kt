package com.example.projetsyncapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey val _id: String,
    val title: String,
    val progress: Int,
    val deadline: String
)
