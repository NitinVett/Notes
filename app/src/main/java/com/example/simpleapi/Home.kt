package com.example.simpleapi

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(modifier: Modifier,list: List<String>){
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Text(text = "My Notes", modifier = Modifier.align(Alignment.CenterHorizontally),style = MaterialTheme.typography.titleLarge)


        for (notes in list.chunked(2)) {
            var noteWidth = Modifier.fillMaxWidth()
            if (notes.size == 1){
                noteWidth = Modifier.fillMaxWidth(0.5f)
            }
            Row(modifier = noteWidth,horizontalArrangement = Arrangement.spacedBy(12.dp)){
                Button(onClick = {}, modifier = modifier.weight(0.5f).height(150.dp),shape = RoundedCornerShape(25.dp)) {
                    Text(notes[0])
                }
                if (notes.size > 1) {
                    Button(
                        onClick = {},
                        modifier = modifier.weight(0.5f).height(150.dp),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text(notes[1])
                    }
                }

            }

        }
    }
}
