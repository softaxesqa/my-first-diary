package com.example.myfirstdiary.utils

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.ui.theme.Poppins



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategorySelectionSheet(
    currentSelectedId: Int,
    categoriesList: List<Category>, // Categories baahar se pass karein
    onDismiss: () -> Unit,
    onCategorySelect: (Int) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 40.dp)
        ) {
            Text(
                text = stringResource(R.string.select_category),
                fontFamily = Poppins,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                color = Color(0xFF212121)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Loop through the provided list
            categoriesList.forEach { cat ->
                CategoryItem(
                    category = cat,
                    isSelected = cat.id == currentSelectedId,
                    onSelect = onCategorySelect
                )
            }
        }
    }
}