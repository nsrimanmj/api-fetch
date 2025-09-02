package com.project.animeactivity.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AnimeCard(){

    val title by remember { mutableStateOf("Naruto") }
    val source by remember { mutableStateOf("AnimeList") }
    val episodes by remember { mutableStateOf("24") }
    val status by remember { mutableStateOf("Airing") }
    val season by remember { mutableStateOf("") }


    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.clip(RoundedCornerShape(8.dp))

    ){
        Column(
            modifier = Modifier.background(Color.White).fillMaxWidth().padding(8.dp)
        ){
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Text(text = "$episodes episodes", fontWeight = FontWeight.Thin, fontSize = 6.sp, modifier = Modifier.padding(end = 8.dp))
                Text(text = status, fontWeight = FontWeight.Thin, fontSize = 6.sp, modifier = Modifier.padding(horizontal = 8.dp))
            }
        }
    }

}



@Preview
@Composable
fun AnimeCardPreview(){
    AnimeCard()
}