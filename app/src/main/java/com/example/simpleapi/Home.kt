package com.example.simpleapi

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(modifier: Modifier, list: List<String>, onNavigateToNote: (String) -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                color = Color.Black
            )
            .padding(16.dp)
    ) {

        Text(
            text = "My Notes",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 24.dp),
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                color = Color.White
            )
        )


        for (notes in list.chunked(2)) {
            var noteWidth = Modifier.fillMaxWidth()
            if (notes.size == 1) {
                noteWidth = Modifier.fillMaxWidth(0.5f)
            }

            Row(
                modifier = noteWidth
                    .height(180.dp)
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                NoteCard(modifier = Modifier.weight(0.5F),
                    gradientColor1 = Color(0xFFF093FB),
                    gradientColor2 = Color(0xFF764BA2),
                    title = notes[0],
                    onClick = { onNavigateToNote(notes[0]) }
                )



                if (notes.size > 1) {
                    NoteCard(
                        modifier = Modifier.weight(0.5F),
                        gradientColor1 = Color(0xFF36D1DC),
                        gradientColor2 = Color(0xFF5B86E5),
                        title = notes[1],
                        onClick = { onNavigateToNote(notes[0]) }
                    )

                    }
                }
            }
        }
    }


@Composable
fun NoteCard(modifier: Modifier, gradientColor1:Color, gradientColor2:Color,title:String, onClick: () -> Unit){
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxHeight()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(20.dp),
            ),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(2.dp,gradientColor2)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            gradientColor1,
                            gradientColor2
                        )
                    )
                )
        ) {
            Text(
                text = title,
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp
                ),
                textAlign = TextAlign.Center,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
            )
        }
    }
}