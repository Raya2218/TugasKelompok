package com.example.tugaskelompok

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ==============================
        // 🌀 SPINNER - Kategori Hewan
        // ==============================
        val kategoriHewan = arrayOf("Mamalia", "Reptil", "Burung", "Ikan")
        val spinnerHewan = findViewById<Spinner>(R.id.spinner)
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            kategoriHewan
        )
        spinnerHewan.adapter = spinnerAdapter

        spinnerHewan.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: android.widget.AdapterView<*>,
                view: android.view.View,
                position: Int,
                id: Long
            ) {
                val selected = kategoriHewan[position]
                Toast.makeText(this@MainActivity, "Kategori: $selected", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        })

        // ==============================
        // 📋 LISTVIEW - Daftar Buah
        // ==============================
        val daftarBuah = arrayOf("Apel", "Jeruk", "Mangga", "Pisang", "Semangka")
        val listView = findViewById<ListView>(R.id.listView)

        val listAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            daftarBuah
        )
        listView.adapter = listAdapter

        listView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Kamu memilih: ${daftarBuah[position]}", Toast.LENGTH_SHORT).show()
        }

        // ==============================
        // 🔁 RECYCLERVIEW - Daftar Kota
        // ==============================
        val daftarKota = listOf("Jakarta", "Bandung", "Surabaya", "Medan", "Yogyakarta")
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = KotaAdapter(daftarKota)
    }
}
