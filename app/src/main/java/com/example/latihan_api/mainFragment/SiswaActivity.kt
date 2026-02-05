package com.example.latihan_api

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.latihan_api.adapter.SiswaAdapter
import com.example.latihan_api.databinding.FragmentSiswaActivityBinding
import com.example.latihan_api.model.Siswa
import com.example.latihan_api.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SiswaActivity : Fragment() {

    private var _binding: FragmentSiswaActivityBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapterSiswa: SiswaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSiswaActivityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        fetchDataSiswa()
        setupSearchView()
    }

    private fun setupRecyclerView() {
        adapterSiswa = SiswaAdapter(arrayListOf())

        binding.rvSiswa.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = adapterSiswa
            setHasFixedSize(true)
        }
    }

    private fun fetchDataSiswa() {
        RetrofitClient.api.getDataSiswa().enqueue(object : Callback<Siswa.SiswaResponse> {
            override fun onResponse(
                call: Call<Siswa.SiswaResponse>,
                response: Response<Siswa.SiswaResponse>
            ) {
                if (response.isSuccessful) {
                    val listData = response.body()?.data
                    if (listData != null) {
                        adapterSiswa.updateData(listData)
                    }
                }
            }

            override fun onFailure(call: Call<Siswa.SiswaResponse>, t: Throwable) {
                Log.e("API_ERROR", "Gagal mengambil data: ${t.message}")
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                adapterSiswa.filter(newText.orEmpty())
                return true
            }
        })
    }
}