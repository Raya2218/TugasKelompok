package com.example.tugaskelompok

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adapter untuk menampilkan daftar nama kota di RecyclerView
class KotaAdapter(private val daftarKota: List<String>) :
    RecyclerView.Adapter<KotaAdapter.ViewHolder>() {

    // ViewHolder: merepresentasikan 1 item tampilan kota
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textKota: TextView = view.findViewById(R.id.textKota)
    }

    // Inflate layout item_kota.xml untuk setiap item RecyclerView
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kota, parent, false)
        return ViewHolder(view)
    }

    // Menampilkan data kota berdasarkan posisi
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val namaKota = daftarKota[position]
        holder.textKota.text = namaKota

        // Contoh aksi klik item
        holder.itemView.setOnClickListener {
            android.widget.Toast.makeText(
                holder.itemView.context,
                "Kota: $namaKota",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Jumlah item di RecyclerView
    override fun getItemCount() = daftarKota.size
}
