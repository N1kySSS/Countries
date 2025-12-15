package com.ortin.countries.presentation.component

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.ortin.countries.R
import com.ortin.countries.domain.model.CountryBaseModel
import com.ortin.countries.presentation.ui.LocalDimensions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(
    modifier: Modifier,
    searchQuery: String = "",
    isSearchActive: Boolean = false,
    elementsColor: Color = Color.Blue,
    onQueryChange: (String) -> Unit = {},
    onClearQueryClick: () -> Unit = {},
    onLeadingIconClick: () -> Unit = {},
    onTrailingIconClick: () -> Unit = {},
    backgroundColor: Color = Color.White,
    trailingIcon: ImageVector? = Icons.Default.Search,
    suggestions: List<CountryBaseModel> = emptyList(),
    onSuggestionClick: (CountryBaseModel) -> Unit = {},
    text: String = stringResource(R.string.app_name),
    leadingIcon: ImageVector? = Icons.AutoMirrored.Default.ArrowBack
) {
    val dimensions = LocalDimensions.current

    val shape = remember { RoundedCornerShape(dimensions.corners.cornerM) }

    Box(
        modifier = modifier
            .clip(shape)
            .fillMaxWidth()
            .height(dimensions.otherDimensions.topBarHeight)
            .background(
                color = backgroundColor,
                shape = shape
            )
            .border(
                width = dimensions.borderDimensions.borderM,
                color = elementsColor,
                shape = shape
            )
            .padding(horizontal = dimensions.paddings.paddingS),
    ) {
        if (isSearchActive) {
            ExposedDropdownMenuBox(
                expanded = suggestions.isNotEmpty(),
                onExpandedChange = {}
            ) {
                SearchField(
                    modifier = Modifier
                        .menuAnchor(
                            type = MenuAnchorType.PrimaryEditable,
                            enabled = true
                        )
                        .align(Alignment.Center),
                    query = searchQuery,
                    elementsColor = elementsColor,
                    onQueryChange = onQueryChange,
                    onClearQueryClick = onClearQueryClick
                )

                ExposedDropdownMenu(
                    expanded = suggestions.isNotEmpty(),
                    onDismissRequest = {}
                ) {
                    suggestions.forEach { country ->
                        DropdownMenuItem(
                            text = { Text(country.name.common) },
                            onClick = {
                                onSuggestionClick(country)
                            }
                        )
                    }
                }
            }
        } else {

            leadingIcon?.let {
                IconButton(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(dimensions.iconDimensions.sizeM)
                        .clip(CircleShape)
                        .border(
                            width = dimensions.borderDimensions.borderS,
                            color = elementsColor,
                            shape = CircleShape
                        ),
                    onClick = onLeadingIconClick
                ) {
                    Icon(
                        modifier = Modifier
                            .size(dimensions.iconDimensions.sizeS)
                            .align(Alignment.Center),
                        imageVector = it,
                        contentDescription = stringResource(R.string.leading_icon_description),
                        tint = elementsColor
                    )
                }
            }

            Text(
                modifier = Modifier.align(Alignment.Center),
                text = text,
                textAlign = TextAlign.Center,
                style = TextStyle(
                    color = elementsColor,
                    fontSize = dimensions.textDimensions.fontM,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = dimensions.textDimensions.letterSpacing,
                )
            )

            trailingIcon?.let {
                IconButton(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(dimensions.iconDimensions.sizeM)
                        .clip(CircleShape)
                        .border(
                            width = dimensions.borderDimensions.borderS,
                            color = elementsColor,
                            shape = CircleShape
                        ),
                    onClick = onTrailingIconClick
                ) {
                    Icon(
                        modifier = Modifier
                            .size(dimensions.iconDimensions.sizeS)
                            .align(Alignment.Center),
                        imageVector = it,
                        contentDescription = stringResource(R.string.trailing_icon_description),
                        tint = elementsColor
                    )
                }
            }
        }
    }
}
