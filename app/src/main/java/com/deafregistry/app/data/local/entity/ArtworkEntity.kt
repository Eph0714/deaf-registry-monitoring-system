package com.deafregistry.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "artworks")
data class ArtworkEntity(
    @PrimaryKey val id: Int,
    val folderId: Int,
    val fileName: String,
    val publicUrlOriginal: String,
    val publicUrlOptimized: String,
    val publicUrlThumbnail: String,
    val format: String,
    val widthPx: Int,
    val heightPx: Int,
    val originalSizeBytes: Int,
    val optimizedSizeBytes: Int,
    val publishStatus: String,
    val deletedStatus: String,
    val uploadedBy: Int?,
    val uploadedByName: String?,
    val uploadedAt: String,
    val publishedAt: String?,
    val deletedAt: String?
)
