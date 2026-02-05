package com.example.latihan_api.model

class Siswa {
    data class SiswaResponse(
        val status: Int = 0,
        val message: String = "",
        val data: ArrayList<DataSiswa> = arrayListOf(),
    )

    data class DataSiswa(
        val foto: String = "",
        val nama: String = "",
        val username: String = "",
        val password: String = "",
        val kelas: String = "",
        val jurusan: String = "",
        val group_kelas: String = "",
        val tanggal_lahir: String = "",
    )
}