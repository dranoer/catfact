package com.buut.catfact.ui.view.fact

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.buut.catfact.R
import com.buut.catfact.ui.view.component.ErrorView
import com.buut.catfact.ui.view.component.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FactScreen(
    navigateToFavs: () -> Unit,
    viewModel: FactViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val favs by viewModel.favs.collectAsState()

    FactContent(
        state = state,
        isFavsEmpty = favs.isEmpty(),
        onFactClick = { viewModel.getFact() },
        onSeeFavsClick = navigateToFavs,
        onFavClick = { viewModel.saveFav() },
        modifier = Modifier.fillMaxSize()
    )
}

@Composable
private fun FactContent(
    state: FactUiState,
    isFavsEmpty: Boolean,
    onFactClick: () -> Unit,
    onSeeFavsClick: () -> Unit,
    onFavClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (state) {
                    is FactUiState.Loading -> LoadingView()
                    is FactUiState.Error -> ErrorView(state.message, onFactClick)
                    is FactUiState.Success -> FactCard(state.fact, onFavClick)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        FactActions(
            isFavsEmpty = !isFavsEmpty,
            onNewFactClick = onFactClick,
            onSeeFavsClick = onSeeFavsClick
        )
    }
}

@Composable
private fun FactActions(
    isFavsEmpty: Boolean,
    onNewFactClick: () -> Unit,
    onSeeFavsClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onNewFactClick,
            modifier = Modifier
                .weight(1f)
                .height(64.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = stringResource(R.string.new_fact),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }

        Button(
            enabled = isFavsEmpty,
            onClick = onSeeFavsClick,
            modifier = Modifier
                .weight(1f)
                .height(64.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = stringResource(R.string.favs),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FactScreenPreview() {
    MaterialTheme {
        FactScreen({})
    }
}