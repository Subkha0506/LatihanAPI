package com.example.latihan_api.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.latihan_api.databinding.LayoutSiswaGridBinding
import com.example.latihan_api.model.Siswa

class SiswaAdapter (private var listSiswa: List<Siswa.DataSiswa>) :
    RecyclerView.Adapter<SiswaAdapter.SiswaViewHolder>() {

    private var listSiswaFull: List<Siswa.DataSiswa> = listSiswa

    inner class SiswaViewHolder(private val binding: LayoutSiswaGridBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Siswa.DataSiswa) {
            binding.apply {
                txtNama.text = item.nama
                txtTglLahir.text = item.tanggal_lahir
                val kelasJurusan = "${item.jurusan} (${item.group_kelas})"
                txtKelasJurusan.text = kelasJurusan

                Glide.with(itemView.context)
                    .load(item.foto)
                    .placeholder(android.R.drawable.progress_horizontal)
                    .error(android.R.drawable.stat_notify_error)
                    .into(imgFoto)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SiswaViewHolder {
        val binding = LayoutSiswaGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SiswaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SiswaViewHolder, position: Int) {
        holder.bind(listSiswa[position])
    }

    override fun getItemCount(): Int = listSiswa.size

    fun updateData(newList: List<Siswa.DataSiswa>) {
        this.listSiswa = newList
        this.listSiswaFull = newList
        notifyDataSetChanged()
    }

    fun filter(query: String) {
        listSiswa = if (query.isEmpty()) {
            listSiswaFull
        } else {
            listSiswaFull.filter {
                it.nama.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
    }

}