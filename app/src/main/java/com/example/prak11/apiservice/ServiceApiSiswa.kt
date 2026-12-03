package com.example.prak11.apiservice

import com.example.prak11.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ServiceApiSiswa {

    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<Void>

    @GET("baca1Teman.php")
    suspend fun getSatuSiswa(
        @Query("id") id: Int
    ): DataSiswa

    @POST("editTM.php")
    suspend fun editSatuSiswa(
        @Query("id") id: Int,
        @Body dataSiswa: DataSiswa
    ): Response<Void>

    @GET("deleteTM.php")
    suspend fun hapusSatuSiswa(
        @Query("id") id: Int
    ): Response<Void>
}