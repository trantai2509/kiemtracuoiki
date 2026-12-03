package ute.udn.khovattu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    lateinit var edtmaquay: EditText
    lateinit var edttenvattu: EditText
    lateinit var edttondau: EditText
    lateinit var btnthem: Button
    lateinit var txtdangchon: TextView
    lateinit var rvVatTu: RecyclerView

    val dsvattu = mutableListOf<VatTu>()
    lateinit var adapter: VatTuAdapter
    var demma = 0
    var madangchon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        edttenvattu= findViewById(R.id.edtTenVatTu)
        edttondau= findViewById(R.id.edtTonDau)
        btnthem = findViewById(R.id.btnThem)
        txtdangchon = findViewById(R.id.txtDangChon)
        rvVatTu = findViewById(R.id.rvVatTu)

        adapter = VatTuAdapter(dsvattu) {ma ->
            xuLyChonDong(ma)
        }
        val rvvattu = null
        rvvattu.layoutManager = LinearLayoutManager(this)
        rvvattu.adapter = adapter
        btnthem.setOnClickListener { themVatTu_2139 }
    }
    fun xuLyChonDong(ma:String) {
        val vt = dsvattu.find { it.maVatTu_2139==ma}?: return
        madangchon = ma
        txtdangchon.text = "Đang chọn: ${vt.maVatTu_2139}- ${vt.tenVatTu_2139} (Tồn: ${vt.tonDau_2139}"
        val noidung = "mã vật tư: ${vt.maVatTu_2139}\n" +
                "Tên đầy đủ: ${vt.tenVatTu_2139}" +
                "Tên viết tắt: ${vt.tenVietTat_2139}" +
                "Số lượng ban đầu: ${vt.tonDau_2139}" +
                "Phân loại: ${vt.nhomTon_2139}"
        AlertDialog.Builder(this)
            .setTitle("Chi tiết vật tư")
            .setMessage(noidung)
            .setPoPositiveButton("Đóng", null)
            .show()
    }
    fun themVatTu_2139() {
        val ten = edttenvattu.text.toString().chuanHoaTen_2139()
        val ton = edttondau.text.toString().trim().toIntOrNull() ?: 1
        demma ++
        val ma = QuyTacVatTu_2139.taoMaVatTu_2139(demma)
        val vietTat = ten.vietTatTen_2139()
        val nhom = QuyTacVatTu_2139.phanLoai_2139(ton)
        val vt = VatTu(ma, ten, ton, vietTat, nhom)
        dsvattu.add(vt)
        adapter.notifyItemInserted(dsvattu.size-1)

        edttenvattu.setText("")
        edttondau.setText("")
        edttenvattu.error = null
        edttondau.error = null
    }
}