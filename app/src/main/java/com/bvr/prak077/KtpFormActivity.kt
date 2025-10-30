package com.bvr.prak077

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class KtpFormActivity : AppCompatActivity() {

    private lateinit var etNamaLengkap: EditText
    private lateinit var etNik: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRt: EditText
    private lateinit var etRw: EditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var actStatusPernikahan: AutoCompleteTextView

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ktp_form)

        db = AppDatabase.getDatabase(this)

        etNamaLengkap = findViewById(R.id.et_nama_lengkap)
        etNik = findViewById(R.id.et_nik)
        etKabupaten = findViewById(R.id.et_kabupaten)
        etKecamatan = findViewById(R.id.et_kecamatan)
        etDesa = findViewById(R.id.et_desa)
        etRt = findViewById(R.id.et_rt)
        etRw = findViewById(R.id.et_rw)
        rgJenisKelamin = findViewById(R.id.rg_jenis_kelamin)
        actStatusPernikahan = findViewById(R.id.act_status_pernikahan)

        val statusPernikahanAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            arrayOf("Belum Kawin", "Kawin", "Cerai Hidup", "Cerai Mati")
        )
        actStatusPernikahan.setAdapter(statusPernikahanAdapter)

        findViewById<Button>(R.id.btn_simpan_data).setOnClickListener { simpanData() }
        findViewById<Button>(R.id.btn_reset_data).setOnClickListener { resetData() }
    }

    private fun simpanData() {
        if (isDataValid()) {
            val namaLengkap = etNamaLengkap.text.toString()
            val nik = etNik.text.toString()
            val kabupaten = etKabupaten.text.toString()
            val kecamatan = etKecamatan.text.toString()
            val desa = etDesa.text.toString()
            val rt = etRt.text.toString()
            val rw = etRw.text.toString()
            val selectedRadioButtonId = rgJenisKelamin.checkedRadioButtonId
            val jenisKelamin = findViewById<RadioButton>(selectedRadioButtonId).text.toString()
            val statusPernikahan = actStatusPernikahan.text.toString()

            GlobalScope.launch {
                db.ktpDao().insert(
                    Ktp(
                        namaLengkap = namaLengkap,
                        nik = nik,
                        kabupaten = kabupaten,
                        kecamatan = kecamatan,
                        desa = desa,
                        rt = rt,
                        rw = rw,
                        jenisKelamin = jenisKelamin,
                        statusPernikahan = statusPernikahan
                    )
                )
            }
            Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
            finish() // Go back to MainActivity
        } else {
            AlertDialog.Builder(this)
                .setTitle("Data Tidak Lengkap")
                .setMessage("DATA BELUM DIISI SEMUA")
                .setPositiveButton("OK", null)
                .show()
        }
    }

    private fun resetData() {
        etNamaLengkap.text.clear()
        etNik.text.clear()
        etKabupaten.text.clear()
        etKecamatan.text.clear()
        etDesa.text.clear()
        etRt.text.clear()
        etRw.text.clear()
        rgJenisKelamin.clearCheck()
        actStatusPernikahan.text.clear()
    }

    private fun isDataValid(): Boolean {
        return etNamaLengkap.text.isNotEmpty() &&
                etNik.text.isNotEmpty() && etNik.text.length == 16 &&
                etKabupaten.text.isNotEmpty() &&
                etKecamatan.text.isNotEmpty() &&
                etDesa.text.isNotEmpty() &&
                etRt.text.isNotEmpty() &&
                etRw.text.isNotEmpty() &&
                rgJenisKelamin.checkedRadioButtonId != -1 &&
                actStatusPernikahan.text.isNotEmpty()
    }
}
