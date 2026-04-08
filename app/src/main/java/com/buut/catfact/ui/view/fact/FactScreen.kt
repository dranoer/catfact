package com.buut.catfact.ui.view.fact

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.buut.catfact.R
import com.buut.catfact.ui.model.FactUiModel
import com.buut.catfact.ui.view.component.ErrorView
import com.buut.catfact.ui.view.component.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FactScreen(
    navigateToFavs: () -> Unit,
    viewModel: FactViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = stringResource(R.string.app_name), fontWeight = FontWeight.Bold)
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        FactContent(
            state = state,
            onNewFactClick = { viewModel.getFact() },
            onSeeFavsClick = navigateToFavs,
            onFavClick = { viewModel.saveFav() },
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        )
    }
}

@Composable
private fun FactContent(
    state: FactUiState,
    onNewFactClick: () -> Unit,
    onSeeFavsClick: () -> Unit,
    onFavClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fact = (state as? FactUiState.Success)?.fact
    val isLoading = state is FactUiState.Loading
    val error = (state as? FactUiState.Error)?.message

    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isLoading -> LoadingView()
                    error != null -> ErrorView(error, onNewFactClick)
                    fact != null -> FactCard(fact, onFavClick)
                }
            }
        }

        Button(onClick = onNewFactClick) {
            Text(stringResource(R.string.new_fact))
        }

        Button(onClick = { onSeeFavsClick() }) {
            Text(stringResource(R.string.see_favs))
        }
    }
}

@Composable
private fun FactCard(fact: FactUiModel, onFavClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(verticalArrangement = Arrangement.Top) {
        IconButton(onClick = onFavClick) {
            Icon(
                imageVector = if (fact.isFav == true) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = null,
                tint = if (fact.isFav == true) Color.Red else MaterialTheme.colorScheme.outline
            )
        }
        Text(
            text = fact.fact,
            textAlign = TextAlign.Center,
            maxLines = 6,
            style = MaterialTheme.typography.titleMedium,
            modifier = modifier.padding(8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FactScreenPreview() {
    MaterialTheme {
        FactScreen({})
    }
}