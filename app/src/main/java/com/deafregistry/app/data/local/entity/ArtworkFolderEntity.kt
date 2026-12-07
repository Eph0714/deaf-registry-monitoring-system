package com.deafregistry.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "artwork_folders")
data class ArtworkFolderEntity(
    @PrimaryKey val id: Int,
    val parentId: Int?,
    val name: String,
    val createdBy: Int?,
    val createdAt: String,
    val updatedAt: String,
    val imageCount: Int,
    val subfolderCount: Int,
    val coverUrl: String?
)
