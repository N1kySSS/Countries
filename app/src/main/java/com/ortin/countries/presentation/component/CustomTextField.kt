package com.ortin.countries.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.ortin.countries.presentation.ui.LocalDimensions

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    text: String,
    labelText: String,
    textColor: Color = Color.Black,
    borderColor: Color = Color.Blue,
    labelTextColor: Color = Color.Blue,
    backGroundColor: Color = Color.Transparent,
) {
    val dimensions = LocalDimensions.current

    val textStyle = remember {
        TextStyle(
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Normal,
            letterSpacing = dimensions.textDimensions.letterSpacing,
        )
    }

    val shape = remember {
        RoundedCornerShape(dimensions.corners.cornerS)
    }

    Column(
        modifier = modifier
            .padding(bottom = dimensions.paddings.paddingS)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = labelText,
            overflow = TextOverflow.Ellipsis,
            color = labelTextColor,
            style = textStyle,
            fontSize = dimensions.textDimensions.fontS,
            maxLines = 1,
        )

        Row(
            modifier = modifier
                .padding(vertical = dimensions.paddings.paddingS)
                .background(
                    color = backGroundColor,
                    shape = shape
                )
                .border(
                    width = dimensions.borderDimensions.borderM,
                    color = borderColor,
                    shape = shape
                )
                .fillMaxWidth(),
        ) {
            Text(
                modifier = Modifier.padding(dimensions.paddings.paddingsXS),
                text = text,
                overflow = TextOverflow.Ellipsis,
                color = textColor,
                style = textStyle,
                fontSize = dimensions.textDimensions.fontM,
                maxLines = 1,
            )
        }
    }
}
