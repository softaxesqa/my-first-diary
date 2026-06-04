package com.example.myfirstdiary.utils

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WheelPicker(
    items: List<String>,
    initialIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    // 1. Aik constant height fix karein (e.g., 50.dp)
    val itemHeight = 50.dp
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = initialIndex)
    val snapBehavior = rememberSnapFlingBehavior(lazyListState = listState)

    val selectedIndex by remember {
        derivedStateOf { listState.firstVisibleItemIndex }
    }

    LaunchedEffect(selectedIndex) {
        onItemSelected(selectedIndex)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxWidth().height(itemHeight * 3) // 3 items dikhaye ga
    ) {
        // Selection Lines - Inka darmiyani gap itemHeight ke barabar hona chahiye
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            HorizontalDivider(modifier = Modifier.width(70.dp), thickness = 1.dp, color = Color.Black)
            Spacer(modifier = Modifier.height(itemHeight)) // Bilkul item jitna gap
            HorizontalDivider(modifier = Modifier.width(70.dp), thickness = 1.dp, color = Color.Black)
        }

        LazyColumn(
            state = listState,
            flingBehavior = snapBehavior,
            modifier = Modifier.fillMaxSize(),
            // Center padding taake pehla item black lines ke darmiyan aa sakay
            contentPadding = PaddingValues(vertical = itemHeight),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(items) { index, item ->
                val isSelected = selectedIndex == index
                Box(
                    modifier = Modifier
                        .height(itemHeight) // Har item ki height fix kar di
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item,
                        fontSize = if (isSelected) 22.sp else 18.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) Color.Black else Color.LightGray
                    )
                }
            }
        }
    }
}