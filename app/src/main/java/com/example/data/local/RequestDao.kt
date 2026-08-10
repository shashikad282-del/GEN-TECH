package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ClientRequest
import kotlinx.coroutines.flow.Flow

@Dao
interface RequestDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequest(request: ClientRequest): Long

    @Update
    suspend fun updateRequest(request: ClientRequest)

    @Query("UPDATE client_requests SET status = :status, updatedAt = :updatedAt WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String, updatedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM client_requests WHERE id = :id")
    suspend fun deleteRequestById(id: Long)

    @Query("SELECT * FROM client_requests ORDER BY createdAt DESC")
    fun getAllRequests(): Flow<List<ClientRequest>>

    @Query("SELECT * FROM client_requests WHERE id = :id")
    suspend fun getRequestById(id: Long): ClientRequest?

    @Query("SELECT * FROM client_requests WHERE requestId = :requestId LIMIT 1")
    suspend fun getRequestByRequestId(requestId: String): ClientRequest?

    @Query("SELECT * FROM client_requests WHERE requestId LIKE '%' || :query || '%' OR fullName LIKE '%' || :query || '%' OR mobileNumber LIKE '%' || :query || '%' OR service LIKE '%' || :query || '%' ORDER BY createdAt DESC")
    fun searchRequests(query: String): Flow<List<ClientRequest>>
}
