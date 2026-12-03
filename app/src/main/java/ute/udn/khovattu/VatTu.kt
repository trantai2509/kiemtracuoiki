package ute.udn.khovattu

data class VatTu (
    val maVatTu_2139: String,
    val tenVatTu_2139: String,
    val tonDau_2139: Int,
    val tenVietTat_2139: String,
    val nhomTon_2139: String
)

fun String.chuanHoaTen_2139(): String {
    return this.trim()
}

fun String.vietTatTen_2139(): String {
    val t = this.trim()
    if (t.isEmpty()) return ""
    return t.split(Regex("\\s+"))
        .map { it[0].uppercaseChar()}
        .joinToString("")
}

object QuyTacVatTu_2139 {
    fun taoMaVatTu_2139(soThuTu: Int): String {
        return "VT$soThuTu"
    }
    fun phanLoai_2139(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Tồn ít"
            in 4..6 -> "tồn vừa"
            in 7..9 -> "tồn nhiều"
            else -> "không tồn tại"
        }
    }
}