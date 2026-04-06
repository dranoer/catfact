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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.buut.catfact.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FactScreen() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.app_name)) }
            )
        }
    ) { padding ->
        FactContent(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        )
    }
}

@Composable
private fun FactContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(30.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(25.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "A cat's hearing is much more sensitive than humans and dogs.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(25.dp)
            )
        }

        Button(onClick = {}, shape = RoundedCornerShape(25.dp)) {
            Text(stringResource(R.string.new_fact))
        }
    }
}

@Preview
@Composable
private fun FactScreenPreview() {
    FactScreen()
}