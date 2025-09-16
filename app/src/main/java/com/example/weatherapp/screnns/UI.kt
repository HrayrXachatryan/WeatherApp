package com.example.weatherapp.screnns

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapp.data.WeatherModel
import com.example.weatherapp.ui.theme.BlueLight
import java.time.format.TextStyle

@Composable
fun MainList(list: List<WeatherModel>, currentDay: MutableState<WeatherModel>){
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        itemsIndexed(
            list
        ) { _, item ->
            ListItem(item,currentDay)
        }
    }
}

@Composable
fun  ListItem (item : WeatherModel,currentDay: MutableState<WeatherModel>){
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 3.dp)
            .clickable {
                if (item.hours.isEmpty()) return@clickable
                currentDay.value = item
            },
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = BlueLight
        ),
        shape = RoundedCornerShape(5.dp),

    ){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.padding(
                    start = 8.dp,
                    top = 5.dp,
                    bottom = 5.dp
                )
            ) {
                Text(
                    text = item.time,
                    color = Color.White,
                )
                Text(
                    text = item.condition,
                    color = Color.White,
                )
            }
            Text(
                text = item.currentTemp.ifEmpty { "${item.maxTemp.toFloat().toInt()}°C/${item.minTemp.toFloat().toInt()}°C" },
                color = Color.White,
                fontSize = 20.sp
            )
            AsyncImage(
                model = "https:${item.icon}",
                contentDescription = "Weather Icon",
                modifier = Modifier
                    .padding(end = 8.dp)
                    .size(35.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun DialogSearch (dialogState: MutableState<Boolean>,onSubmit : (String) -> Unit){
    val dialogText = remember {mutableStateOf("") }
    AlertDialog(
        onDismissRequest = {
            dialogState.value = false
        },
        confirmButton = {
            TextButton(onClick = {
                onSubmit(dialogText.value)
                dialogState.value = false
            }) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                dialogState.value = false
            }) {
                Text("Cancel")
            }
        },
        title = {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enter the name of the city")
                TextField(value = dialogText.value, onValueChange = {
                    dialogText.value = it
                })
            }
        },
//        containerColor = Color(0x6603A9F4),
//        tonalElevation = 8.dp
    )


}