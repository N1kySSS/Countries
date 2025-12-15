package com.ortin.countries.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.ortin.countries.R
import com.ortin.countries.domain.model.CurrencyModel
import com.ortin.countries.presentation.component.CustomTopBar
import com.ortin.countries.presentation.navigation.ScreenRoutes
import com.ortin.countries.presentation.ui.LocalDimensions
import com.ortin.countries.presentation.ui.clickableWithoutIndication
import com.ortin.countries.presentation.viewModel.MainScreenViewModel
import com.ortin.countries.presentation.viewModel.ScreenUiState
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainScreen(navController: NavController) {
    val dimensions = LocalDimensions.current

    val viewModel: MainScreenViewModel = koinViewModel()
    val countries by viewModel.countries.collectAsStateWithLifecycle()
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val suggestions by viewModel.countriesSuggestions.collectAsStateWithLifecycle()

    val errorTextStyle = remember {
        TextStyle(
            textAlign = TextAlign.Center,
            color = Color.Red,
            fontSize = dimensions.textDimensions.fontM,
            fontWeight = FontWeight.Normal,
            letterSpacing = dimensions.textDimensions.letterSpacing,
        )
    }

    LazyColumn(
        modifier = Modifier
            .clickableWithoutIndication {
                viewModel.isSearchActive.value = false
            }
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item {
            CustomTopBar(
                modifier = Modifier.padding(dimensions.paddings.paddingL),
                leadingIcon = null,
                onTrailingIconClick = {
                    viewModel.isSearchActive.value = true
                },
                isSearchActive = viewModel.isSearchActive.value,
                searchQuery = searchQuery,
                onQueryChange = { viewModel.onSearchQueryChange(it) },
                onClearQueryClick = { viewModel.onSearchQueryChange("") },
                suggestions = suggestions,
                onSuggestionClick = { country ->
                    viewModel.isSearchActive.value = false
                    viewModel.onSearchQueryChange("")
                    navController.navigate(
                        ScreenRoutes.DetailScreen(
                            flag = country.flags.png,
                            startOfWeek = country.startOfWeek,
                            name = country.name.common,
                            currencies = country.currencies.values.firstOrNull()?.let { currencyString(it) } ?: "",
                            capital = country.capital.firstOrNull() ?: "",
                            region = country.region,
                            language = country.languages.values.firstOrNull() ?: "",
                            area = country.area,
                            flagEmoji = country.flag,
                            population = country.population
                        )
                    )
                }
            )
        }

        when (screenState) {
            ScreenUiState.Init, ScreenUiState.Loading -> {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(dimensions.otherDimensions.circularProgressIndicatorSize)
                            .padding(dimensions.paddings.paddingL),
                        color = Color.Blue,
                    )
                }
            }

            ScreenUiState.Success -> {
                if (countries.isNotEmpty()) {
                    items(
                        items = countries,
                        key = { it.name.common }
                    ) { country ->
                        Row(
                            modifier = Modifier
                                .height(dimensions.otherDimensions.circularProgressIndicatorSize)
                                .padding(horizontal = dimensions.paddings.paddingsXS)
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate(
                                        ScreenRoutes.DetailScreen(
                                            flag = country.flags.png,
                                            startOfWeek = country.startOfWeek,
                                            name = country.name.common,
                                            currencies = country.currencies.values.firstOrNull()?.let { currencyString(it) } ?: "",
                                            capital = country.capital.firstOrNull() ?: "",
                                            region = country.region,
                                            language = country.languages.values.firstOrNull() ?: "",
                                            area = country.area,
                                            flagEmoji = country.flag,
                                            population = country.population
                                        )
                                    )
                                },
                            horizontalArrangement = Arrangement.spacedBy(dimensions.paddings.paddingS),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .fillMaxSize(),
                                model = country.flags.png,
                                placeholder = painterResource(R.drawable.im_flag_default),
                                error = painterResource(R.drawable.im_flag_default),
                                fallback = painterResource(R.drawable.im_flag_default),
                                contentDescription = "Product default image",
                                contentScale = ContentScale.Fit,
                            )

                            Text(
                                text = country.name.common,
                                overflow = TextOverflow.Ellipsis,
                                style = TextStyle(
                                    textAlign = TextAlign.Start,
                                    color = Color.Black,
                                    fontSize = dimensions.textDimensions.fontM,
                                    fontWeight = FontWeight.Normal,
                                    letterSpacing = dimensions.textDimensions.letterSpacing,
                                ),
                            )
                        }

                        HorizontalDivider(
                            modifier = Modifier
                                .padding(horizontal = dimensions.paddings.paddingsXS)
                                .fillMaxWidth(),
                            thickness = dimensions.borderDimensions.borderS,
                            color = Color.Blue
                        )
                    }
                } else {
                    item {
                        Text(
                            text = stringResource(R.string.all_countries_error_text),
                            modifier = Modifier.padding(dimensions.paddings.paddingM),
                            overflow = TextOverflow.Ellipsis,
                            style = errorTextStyle,
                        )
                    }
                }
            }

            ScreenUiState.Error -> {
                item {
                    Text(
                        text = stringResource(R.string.all_countries_error_text),
                        modifier = Modifier.padding(dimensions.paddings.paddingM),
                        overflow = TextOverflow.Ellipsis,
                        style = errorTextStyle,
                    )
                }
            }
        }
    }
}

private fun currencyString(input: CurrencyModel): String = "${input.name} - ${input.symbol}"
