package com.example.bookly_app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.bookly_app.R

val PlayfairDisplay = FontFamily(
    Font(R.font.playfair_display, FontWeight.Normal)
)

val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_semibold, FontWeight.SemiBold),
    Font(R.font.montserrat_bold, FontWeight.Bold)
)

val regular30White = TextStyle(
    fontFamily = PlayfairDisplay,
    fontWeight = FontWeight.Normal,
    fontSize = 30.sp,
    color = White
)

val regular20White = TextStyle(
    fontFamily = PlayfairDisplay,
    fontWeight = FontWeight.Normal,
    fontSize = 20.sp,
    color = White
)

val semiBold18White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.SemiBold,
    fontSize = 18.sp,
    color = White
)

val semiBold14White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.SemiBold,
    fontSize = 14.sp,
    color = White
)

val medium18White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Medium,
    fontSize = 18.sp,
    color = White
)

val medium16White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    color = White
)

val medium15White70 = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Medium,
    fontSize = 15.sp,
    color = White70
)

val medium14White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    color = White
)

val bold16White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Bold,
    fontSize = 16.sp,
    color = White
)

val bold15Black = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Bold,
    fontSize = 15.sp,
    color = Black
)

val bold15White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Bold,
    fontSize = 15.sp,
    color = White
)

val regular14White = TextStyle(
    fontFamily = Montserrat,
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp,
    color = White
)

val BooklyTypography = Typography(
    displayLarge = regular30White,
    titleLarge = regular20White,
    titleMedium = semiBold18White,
    titleSmall = semiBold14White,
    bodyLarge = medium18White,
    bodyMedium = medium14White,
    bodySmall = regular14White,
    labelLarge = bold16White
)
