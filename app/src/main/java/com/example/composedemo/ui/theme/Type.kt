package com.example.composedemo.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.composedemo.BrandColors
import com.example.composedemo.R

val AbrilFatface = FontFamily(
    Font(R.font.abril_fatface_regular)
)

val Montserrat = FontFamily(
    Font(R.font.montserrat_regular),
            Font(R.font.montserrat_bold, FontWeight.Bold)
)

val Poppins = FontFamily(
    Font(R.font.popins_regular),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold)
)

// Set of Material typography styles to start with
val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = AbrilFatface,
        fontWeight = FontWeight.SemiBold,
        fontSize = 36.sp,
        color = BrandColors.charcoal
    ),
    displayMedium = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = BrandColors.charcoal
    ),
    labelSmall = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        color = BrandColors.green
    )
)

val LittleLemonTypography = Typography(
    displayLarge = Typography.displayLarge.copy(fontFamily = Poppins, fontSize = 40.sp),
    displayMedium = Typography.displayMedium.copy(fontFamily = Poppins, fontSize = 28.sp),
    labelSmall = Typography.labelSmall.copy(fontFamily = Poppins, fontSize = 18.sp),
    bodyLarge = Typography.bodyLarge.copy(fontFamily = Poppins, fontSize = 22.sp),
    bodyMedium = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        color = BrandColors.green
    )
)