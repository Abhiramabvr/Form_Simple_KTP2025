package com.bvr.prak077

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class KtpAdapter(private val ktpList: List<Ktp>) : RecyclerView.Adapter<KtpAdapter.KtpViewHolder>() {

    class KtpViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama_lengkap)
        val tvNik: TextView = itemView.findViewById(R.id.tv_nik)
        val tvAlamat: TextView = itemView.findViewById(R.id.tv_alamat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KtpViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_ktp, parent, false)
        return KtpViewHolder(view)
    }

    override fun onBindViewHolder(holder: KtpViewHolder, position: Int) {
        val ktp = ktpList[position]
        holder.tvNama.text = ktp.namaLengkap
        holder.tvNik.text = "NIK: ${ktp.nik}"
        // Assuming the Ktp data class will have these fields
        holder.tvAlamat.text = "Alamat: ${ktp.desa}, ${ktp.kecamatan}, ${ktp.kabupaten}"
    }

    override fun getItemCount() = ktpList.size
}
