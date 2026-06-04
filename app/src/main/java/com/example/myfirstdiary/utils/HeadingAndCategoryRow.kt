package com.example.myfirstdiary.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myfirstdiary.data.model.Category

@Composable
fun HeadingAndCategoryRow(
    heading: String,
    onHeadingChange: (String) -> Unit,
    selectedCategory: Category,
    onCategoryClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 8.dp),
        // SpaceBetween ki bajaye hum Start arrangement use karenge
        // kyunke Weight khud hi space manage kar lega
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 1. TextField ko Weight(1f) dein taake ye bachi hui saari jagah le
        // aur Chip ko side par na dhakelle
        Box(modifier = Modifier.weight(1f)) {
            NoteHeadingField(
                heading = heading,
                onHeadingChange = onHeadingChange,
                cursorColor = Color.Gray
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // 2. Chip ko fix rakhein, ye apne content ke mutabiq jagah legi
        CategoryChip(
            category = selectedCategory,
            onClick = onCategoryClick
        )
    }
}


