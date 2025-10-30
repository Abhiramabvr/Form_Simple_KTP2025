package com.bvr.prak077

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bvr.prak077.databinding.ActivityDetailBinding
import kotlinx.coroutines.launch

class ActivityDetail : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private val db by lazy { AppDatabase.getDatabase(this) }
    private val barangDao by lazy { db.barangDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val barangId = intent.getIntExtra("barang_id", -1)
        if (barangId != -1) {
            lifecycleScope.launch {
                val selectedBarang = barangDao.getBarangById(barangId)

                binding.etNama.setText(selectedBarang.nama)
                binding.etJenis.setText(selectedBarang.jenis)
                binding.etharga.setText(selectedBarang.harga.toString())

                binding.btnUpdate.setOnClickListener {
                    val updatedBarang = selectedBarang.copy(
                        nama = binding.etNama.text.toString(),
                        jenis = binding.etJenis.text.toString(),
                        harga = binding.etharga.text.toString().toInt()
                    )
                    lifecycleScope.launch {
                        barangDao.update(updatedBarang)
                        finish()
                    }
                }

                binding.btnDelete.setOnClickListener {
                    lifecycleScope.launch {
                        barangDao.delete(selectedBarang)
                        finish()
                    }
                }
            }
        }
    }
}
