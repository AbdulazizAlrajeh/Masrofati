package com.abdulaziz.masrofati.ui.common

import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun Long.toRiyalText(): String =
    "%,.2f".format(Locale.US, BigDecimal.valueOf(this, 2))

fun LocalTime.toArabicText(): String =
    format(DateTimeFormatter.ofPattern("h:mm a", Locale("ar")))

fun LocalDate.toDayLabel(today: LocalDate = LocalDate.now()): String = when (this) {
    today -> "اليوم"
    today.minusDays(1)-> "أمس"
    else -> format(DateTimeFormatter.ofPattern("EEEE d MMMM", Locale("ar")))
}