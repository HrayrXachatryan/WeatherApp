package com.example.weatherapp.screens

import android.R.attr.text
import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapp.R
import com.example.weatherapp.data.WeatherModel
import com.example.weatherapp.screnns.ListItem
import com.example.weatherapp.screnns.MainList
import com.example.weatherapp.ui.theme.BlueLight
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject


@SuppressLint("ResourceAsColor")
@Composable
fun MainCard(currentDay: MutableState<WeatherModel>,onClickSync:()-> Unit,onClickSearch:()-> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 30.dp, bottom = 5.dp, start = 8.dp, end = 8.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = BlueLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text =currentDay.value.time,
                        fontSize = 15.sp,
                        color = Color.White
                    )
                    AsyncImage(
                        model = "https:${currentDay.value.icon}",
                        contentDescription = "Weather Icon",
                        modifier = Modifier.size(35.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = currentDay.value.city,
                    fontSize = 24.sp,
                    color = Color.White
                )
                Text(
                    text = if (currentDay.value.currentTemp.isNotEmpty()){
                        currentDay.value.currentTemp.toFloat().toInt().toString() + "°C"}else{
                        "${currentDay.value.maxTemp.toFloat().toInt()}°C/${currentDay.value.minTemp.toFloat().toInt()}°C"
                        },
                    fontSize = 65.sp,
                    color = Color.White
                )
                Text(
                    text = currentDay.value.condition,
                    fontSize = 16.sp,
                    color = Color.White
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = {
                        onClickSearch.invoke()
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.search),
                            contentDescription = "Search",
                            tint = Color.White
                        )
                    }
                    Text(text = "${currentDay.value.maxTemp.toFloat().toInt()}°C/${currentDay.value.minTemp.toFloat().toInt()}°C", fontSize = 16.sp, color = Color.White)
                    IconButton(onClick = {
                        onClickSync.invoke()
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.sync),
                            contentDescription = "Sync",
                            tint = Color.White
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TabLayout(daysList : MutableState<List<WeatherModel>>,currentDay: MutableState<WeatherModel>) {
    val tabList = listOf("HOURS", "DAYS")
    val pagerState = rememberPagerState { tabList.size }
    val coroutineScope = rememberCoroutineScope()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
       TabRow(
           selectedTabIndex = pagerState.currentPage,
//           Modifier.background(color = BlueLight),
           containerColor = BlueLight,
           modifier = Modifier
               .clip(RoundedCornerShape(5.dp)),
           contentColor = Color.White,
           indicator = { tabPositions ->
               TabRowDefaults.Indicator(
                   modifier = Modifier
                       .tabIndicatorOffset(tabPositions[pagerState.currentPage]),
                   color = Color.White,
                   height = 3.dp
               )
           },
       ) {
           tabList.forEachIndexed { index, item ->
               Tab(
                   selected =( index == selectedTabIndex),
                   onClick = {
//                        selectedTabIndex = index
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                   },
                   text = {
                       Text(text = item)
                   }

               )
           }
       }
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
//                .background(color = BlueLight,)
        ) { page ->

            val list = when(page){
                0 -> getWeatherByHours(currentDay.value.hours)
                1 -> daysList.value
                else ->  daysList.value
            }

            MainList(list,currentDay)



        }
    }
}


private fun getWeatherByHours (hours: String): List<WeatherModel>{
    if (hours.isEmpty()) return listOf()
    val hoursArray = JSONArray(hours)
    val list = ArrayList<WeatherModel>()
    for (i in 0 until hoursArray.length()){
       val item = hoursArray[i] as JSONObject
        list.add(
            WeatherModel(
                "",
                item.getString("time"),
                item.getString("temp_c").toFloat().toInt().toString() + "°C",
                item.getJSONObject("condition").getString("text"),
                item.getJSONObject("condition").getString("icon"),
                "",
                "",
                ""
            )
        )
    }

    return list
}