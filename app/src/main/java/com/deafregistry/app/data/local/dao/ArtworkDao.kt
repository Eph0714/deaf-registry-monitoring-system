package com.deafregistry.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.deafregistry.app.data.local.entity.ArtworkEntity

@Dao
interface ArtworkDao {
    @Query("SELECT * FROM artworks WHERE folderId = :folderId ORDER BY fileName COLLATE NOCASE ASC")
    suspend fun getByFolder(folderId: Int): List<ArtworkEntity>

    @Query("SELECT * FROM artworks WHERE id = :id")
    suspend fun getById(id: Int): ArtworkEntity?

    @Query("DELETE FROM artworks WHERE folderId = :folderId")
    suspend fun deleteByFolder(folderId: Int)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(artworks: List<ArtworkEntity>)

    // Same reconcile-on-refresh approach as ArtworkFolderDao.replaceForParent - keeps the cache
    // from holding onto images that were deleted/moved out server-side.
    @Transaction
    suspend fun replaceForFolder(folderId: Int, artworks: List<ArtworkEntity>) {
        deleteByFolder(folderId)
        insertAll(artworks)
    }
}
