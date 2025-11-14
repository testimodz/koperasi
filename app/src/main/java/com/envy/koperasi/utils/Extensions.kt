package com.envy.koperasi.utils

import android.content.Context
import android.view.View
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

// Toast Extensions
fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

// Snackbar Extensions
fun View.showSnackbar(message: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, message, duration).show()
}

// View Visibility Extensions
fun View.visible() {
    visibility = View.VISIBLE
}

fun View.gone() {
    visibility = View.GONE
}

fun View.invisible() {
    visibility = View.INVISIBLE
}

// Currency Formatter
fun Double.toRupiah(): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
    return formatter.format(this)
}

fun String.toRupiahDouble(): Double {
    return this.replace("Rp", "")
        .replace(".", "")
        .replace(",", "")
        .trim()
        .toDoubleOrNull() ?: 0.0
}

// Date Formatter
fun String.toFormattedDate(
    inputPattern: String = "yyyy-MM-dd HH:mm:ss",
    outputPattern: String = "dd MMMM yyyy"
): String {
    return try {
        val locale = Locale.forLanguageTag("id-ID")
        val inputFormat = SimpleDateFormat(inputPattern, locale)
        val outputFormat = SimpleDateFormat(outputPattern, locale)
        val date = inputFormat.parse(this)
        outputFormat.format(date ?: Date())
    } catch (e: Exception) {
        this
    }
}
