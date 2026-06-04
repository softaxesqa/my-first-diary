package com.example.myfirstdiary.utils

import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.ui.theme.Poppins


@Composable
fun CategoryTabs(
    categories: List<Category>,
    selectedCategory: Int,
    onCategorySelected: (Int) -> Unit
) {

      val allTabs = remember(categories) {
          listOf(Category(id = 0, name = R.string.all_notes, color = Color(0xFFFF8800), borderColor =Color(0xFFFF8800))) + categories

      }
    val selectedIndex = remember(selectedCategory, allTabs) {
       val index = allTabs.indexOfFirst { it.id == selectedCategory }.coerceAtLeast(0)
        if (index != -1) index else 0
    }
    SecondaryScrollableTabRow(
        selectedTabIndex = selectedIndex,
        edgePadding = 16.dp,
        containerColor = Color.Transparent,
        divider = {},
        indicator = {
            TabRowDefaults.SecondaryIndicator(
                modifier = Modifier.tabIndicatorOffset(selectedIndex),
                height = 3.dp,
                color = Color(0xFFFF8800)
            )

            }

    ) {
        allTabs.forEach { category ->
            val isSelected = category.id == selectedCategory

            Tab(
                selected = isSelected,
                onClick = { onCategorySelected(category.id) }, // UPWARD EVENT
                text = {
                    Text(
                        text = stringResource(category.name),
                        fontFamily = Poppins,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color(0xFFFF8800) else Color.Gray
                    )
                }
            )
        }

    }
}