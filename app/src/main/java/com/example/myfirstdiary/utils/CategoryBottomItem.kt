package com.example.myfirstdiary.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.ui.theme.Poppins

@Composable
fun CategoryItem(
    category: Category,
    isSelected: Boolean,
    onSelect: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp)) // 1. Pehle shape cut karo
            .background(if (isSelected) Color(0xFFFF8800) else Color.Transparent) // 2. Phir background lagao
            .clickable { onSelect(category.id) } // 3. Click effect background ke upar aana chahiye
            .padding(12.dp), // 4. Ab andar ki padding do (Text ke liye)
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(category.name),
            fontFamily = Poppins,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
            color = if (isSelected) Color.White else Color.DarkGray
        )
    }
}