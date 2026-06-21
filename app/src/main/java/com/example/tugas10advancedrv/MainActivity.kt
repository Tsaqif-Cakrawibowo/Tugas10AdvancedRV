package com.example.tugas10advancedrv

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.tugas10advancedrv.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi Data Binding untuk Activity Main
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        // Setup Adapter
        val adapter = DataAdapter()
        binding.recyclerView.adapter = adapter

        // Membuat Data Dummy (Bisa Anda tambah/ubah sendiri)
        val dataList = listOf(
            DataItem(1, "Tugas 1", "Mengerjakan instalasi Android Studio"),
            DataItem(2, "Tugas 2", "Memperbaiki error Gradle dan Kapt"),
            DataItem(3, "Tugas 3", "Mempelajari Advanced RecyclerView"),
            DataItem(4, "Tugas 4", "Mengumpulkan Tugas 10 Tepat Waktu!")
        )

        // Memasukkan data ke dalam adapter
        adapter.submitList(dataList)
    }
}