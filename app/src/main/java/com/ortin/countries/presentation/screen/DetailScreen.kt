package com.ortin.countries.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.ortin.countries.R
import com.ortin.countries.presentation.component.CustomTextField
import com.ortin.countries.presentation.component.CustomTopBar
import com.ortin.countries.presentation.navigation.ScreenRoutes
import com.ortin.countries.presentation.ui.LocalDimensions

@Composable
fun DetailScreen(
    country: ScreenRoutes.DetailScreen?,
    navController: NavController
) {
    val dimensions = LocalDimensions.current

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = dimensions.paddings.paddingS)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CustomTopBar(
            modifier = Modifier.padding(
                horizontal = dimensions.paddings.paddingS,
                vertical = dimensions.paddings.paddingL
            ),
            onLeadingIconClick = {
                navController.popBackStack()
            },
            trailingIcon = null
        )

        country?.let {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = it.name,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(
                        textAlign = TextAlign.Start,
                        color = Color.Black,
                        fontSize = dimensions.textDimensions.fontL,
                        fontWeight = FontWeight.Normal,
                        letterSpacing = dimensions.textDimensions.letterSpacing
                    ),
                )

                AsyncImage(
                    modifier = Modifier
                        .weight(1f)
                        .size(dimensions.otherDimensions.detailImageSize)
                        .fillMaxSize(),
                    model = it.flag,
                    placeholder = painterResource(R.drawable.im_flag_default),
                    error = painterResource(R.drawable.im_flag_default),
                    fallback = painterResource(R.drawable.im_flag_default),
                    contentDescription = "Product default image",
                    contentScale = ContentScale.Fit,
                )
            }

            CustomTextField(
                text = country.region,
                labelText = "Region"
            )

            CustomTextField(
                text = country.capital,
                labelText = "Capital"
            )

            CustomTextField(
                text = country.language,
                labelText = "Language"
            )

            CustomTextField(
                text = country.currencies,
                labelText = "Currencies"
            )

            CustomTextField(
                text = country.startOfWeek,
                labelText = "Start of week"
            )

            CustomTextField(
                text = country.flagEmoji,
                labelText = "Other details"
            )

        } ?: run {
            Text(
                text = stringResource(R.string.all_countries_error_text),
                modifier = Modifier.padding(dimensions.paddings.paddingM),
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(
                    textAlign = TextAlign.Center,
                    color = Color.Red,
                    fontSize = dimensions.textDimensions.fontM,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = dimensions.textDimensions.letterSpacing
                ),
            )
        }
    }
}
