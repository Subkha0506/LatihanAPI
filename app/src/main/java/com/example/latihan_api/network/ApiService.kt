package com.example.latihan_api.network

import com.example.latihan_api.model.Siswa
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("6416d39ed8859bb6461de88627ab89cf/raw/89b43c3430142e6024a4344bfac9972f02289ca5/siswa.json")
    fun getDataSiswa(): Call<Siswa.SiswaResponse>
}