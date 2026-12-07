package com.deafregistry.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.deafregistry.app.data.local.entity.ArtworkFolderEntity

@Dao
interface ArtworkFolderDao {
    @Query("SELECT * FROM artwork_folders WHERE (:parentId IS NULL AND parentId IS NULL) OR parentId = :parentId ORDER BY name COLLATE NOCASE ASC")
    suspend fun getByParent(parentId: Int?): List<ArtworkFolderEntity>

    @Query("SELECT * FROM artwork_folders WHERE id = :id")
    suspend fun getById(id: Int): ArtworkFolderEntity?

    @Query("DELETE FROM artwork_folders WHERE (:parentId IS NULL AND parentId IS NULL) OR parentId = :parentId")
    suspend fun deleteByParent(parentId: Int?)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(folders: List<ArtworkFolderEntity>)

    // Replaces the whole set cached for one parent so folders deleted/renamed server-side don't
    // linger here forever - same reconcile-on-refresh idea as DeafIndividualRepository, just
    // scoped to a parent instead of the whole table since folders are always fetched per-parent.
    @Transaction
    suspend fun replaceForParent(parentId: Int?, folders: List<ArtworkFolderEntity>) {
        deleteByParent(parentId)
        insertAll(folders)
    }
}
