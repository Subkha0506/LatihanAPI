package com.example.latihan_api

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.latihan_api.databinding.ActivityLoginBinding
import com.example.latihan_api.model.Siswa
import com.example.latihan_api.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnlogin.setOnClickListener {
            val username = binding.etusername.text.toString()
            val password = binding.etpassword.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                authenticateUser(username, password)
            } else {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun authenticateUser(userIn: String, passIn: String) {
        RetrofitClient.api.getDataSiswa().enqueue(object : Callback<Siswa.SiswaResponse> {
            override fun onResponse(
                call: Call<Siswa.SiswaResponse>,
                response: Response<Siswa.SiswaResponse>
            ) {
                if (response.isSuccessful) {
                    val listSiswa = response.body()?.data

                    val userMatch = listSiswa?.find { it.username== userIn && it.password == passIn }

                    if (userMatch != null) {
                        Toast.makeText(this@LoginActivity, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                        val intent = Intent(this@LoginActivity, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this@LoginActivity, "Username/Password Salah", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            override fun onFailure(call: Call<Siswa.SiswaResponse>, t: Throwable) {
                Log.e("API_ERROR", t.message.toString())
                Toast.makeText(this@LoginActivity, "Gagal koneksi ke server", Toast.LENGTH_SHORT).show()
            }
        })
    }
}