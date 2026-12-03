package ute.udn.khovattu

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VatTuAdapter (
    private  val ds: List<VatTu>,
    private val onChonMa: (String) -> Unit
    ) : RecyclerView.Adapter<VatTuAdapter.VatTuVH>() {
    class VatTuVH(v: View) : RecyclerView.ViewHolder(v) {
        val txtma: TextView = v.findViewById(R.id.txtmadong)
        val txtten: TextView = v.findViewById(R.id.txttendong)
        val txtton: TextView = v.findViewById(R.id.txttondong)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VatTuVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_vat_tu, parent, false)
        return VatTuVH(v)

    }

    override fun onBindViewHolder(holder: VatTuVH, position: Int) {
        val vt = ds[position]
        holder.txtma.text = "${vt.maVatTu_2139} (${vt.tenVatTu_2139}"
        holder.txtten.text = vt.tenVatTu_2139
        holder.txtton.text = "Tồn đầu: ${vt.tonDau_2139} - ${vt.nhomTon_2139}"
        holder.itemView.setOnClickListener {
            onChonMa(vt.maVatTu_2139)
        }
    }

    override fun getItemCount(): Int = ds.size

}