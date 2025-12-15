package com.ortin.countries.presentation.ui

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal val LocalDimensions = compositionLocalOf { Dimensions() }

internal data class Dimensions(
    val paddings: Paddings = Paddings(),
    val corners: CornerDimensions = CornerDimensions(),
    val iconDimensions: IconDimensions = IconDimensions(),
    val borderDimensions: BorderDimensions = BorderDimensions(),
    val textDimensions: TextDimensions = TextDimensions(),
    val otherDimensions: OtherDimensions = OtherDimensions(),
)

internal data class Paddings(
    val paddingsXXS: Dp = 4.dp,
    val paddingsXS: Dp = 8.dp,
    val paddingS: Dp = 10.dp,
    val paddingM: Dp = 16.dp,
    val paddingL: Dp = 20.dp,
)

internal data class IconDimensions(
    val sizeS: Dp = 24.dp,
    val sizeM: Dp = 40.dp
)

internal data class CornerDimensions(
    val cornerS: Dp = 14.dp,
    val cornerM: Dp = 20.dp,
)

internal data class BorderDimensions(
    val borderS: Dp = 1.dp,
    val borderM: Dp = 2.dp,
)

internal data class TextDimensions(
    val letterSpacing: TextUnit = 0.sp,
    val fontS: TextUnit = 14.sp,
    val fontM: TextUnit = 20.sp,
    val fontL: TextUnit = 30.sp,
)
internal data class OtherDimensions(
    val topBarHeight: Dp = 64.dp,
    val detailImageSize: Dp = 80.dp,
    val circularProgressIndicatorSize: Dp = 120.dp,
)
