package com.example.thirtydaysapp.ui.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.thirtydaysapp.data.Tip


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.clickable

import androidx.compose.runtime.*

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
@Composable
fun TipListScreen(tipList: List<Tip>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(tipList) { tip ->
            TipItem(tip)
        }
    }
}

@Composable
fun TipItem(tip: Tip) {
    // État : visible ou non
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            // ✅ Quand on clique sur l'image, on change l'état "expanded"
            Image(
                painter = painterResource(id = tip.imageRes),
                contentDescription = tip.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clickable { expanded = !expanded } // 👈 Toggle
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = tip.title,
                style = MaterialTheme.typography.titleLarge
            )

            // ✅ Animation : affiche ou masque la description
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = tip.description,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

