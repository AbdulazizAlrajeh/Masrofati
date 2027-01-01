package com.abdulaziz.masrofati.ui.common

import java.math.BigDecimal
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun Long.toRiyalText(): String =
    "%,.2f".format(Locale.US, BigDecimal.valueOf(this, 2))

fun LocalTime.toArabicText(): String =
    format(DateTimeFormatter.ofPattern("h:mm a", Locale("ar")))