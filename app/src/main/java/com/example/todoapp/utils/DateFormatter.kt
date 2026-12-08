package com.example.todoapp.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateFormatter {
    private val format = SimpleDateFormat("dd MMM 'à' HH'h'mm", Locale.FRENCH)

    fun format(millis: Long): String = format.format(Date(millis))
}
