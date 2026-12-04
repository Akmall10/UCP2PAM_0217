package com.example.ternakku.util

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

fun formatRupiah(harga: Int): String {
    val formatter = DecimalFormat("#,###", DecimalFormatSymbols().apply {
        groupingSeparator = '.'
    })
    return "Rp ${formatter.format(harga)}"
}
