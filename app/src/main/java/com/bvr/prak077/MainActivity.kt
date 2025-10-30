package com.bvr.prak077

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var rvKtp: RecyclerView
    private lateinit var btnAddData: Button
    private lateinit var db: AppDatabase
    private lateinit var ktpAdapter: KtpAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)

        rvKtp = findViewById(R.id.rv_ktp)
        btnAddData = findViewById(R.id.btn_add_data)

        rvKtp.layoutManager = LinearLayoutManager(this)

        btnAddData.setOnClickListener {
            startActivity(Intent(this, KtpFormActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadKtpData()
    }

    private fun loadKtpData() {
        GlobalScope.launch {
            val ktpList = db.ktpDao().getAllKtp()
            runOnUiThread {
                ktpAdapter = KtpAdapter(ktpList)
                rvKtp.adapter = ktpAdapter
            }
        }
    }
}
