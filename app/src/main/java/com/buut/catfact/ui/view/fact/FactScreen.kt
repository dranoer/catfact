package com.buut.catfact.ui.view.fact

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.buut.catfact.R
import com.buut.catfact.ui.view.component.ErrorView
import com.buut.catfact.ui.view.component.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FactScreen(viewModel: FactViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.app_name)) }
            )
        }
    ) { padding ->
        FactContent(
            state = state,
            onNewFactClick = { viewModel.getFact() },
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
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(30.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (state) {
            is FactUiState.Loading -> LoadingView()
            is FactUiState.Error -> ErrorView(state.message, {})
            is FactUiState.Success -> {
                Card(
                    shape = RoundedCornerShape(25.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = state.fact.fact,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(25.dp)
                    )
                }

                Button(onClick = { onNewFactClick() }, shape = RoundedCornerShape(25.dp)) {
                    Text(stringResource(R.string.new_fact))
                }
            }
        }
    }
}

@Preview
@Composable
private fun FactScreenPreview() {
    FactScreen()
}