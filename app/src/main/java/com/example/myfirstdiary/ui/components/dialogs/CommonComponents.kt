package com.example.myfirstdiary.ui.components.dialogs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R


@Composable
fun ReminderOptionRow(
    icon: ImageVector, // Icon (Date, Clock, ya Refresh)
    label: Any,      // Jo text nazar aayega
    onClick: () -> Unit // Click karne par kya ho
) {
    // OutlinedCard se wo border wala look aayega jo image mein hai
    OutlinedCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp), // Ek standard height
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0)), // Halka grey border
        colors = CardDefaults.outlinedCardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Icon (Orange tint ke sath)
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFFFF9800), // Aapka Orange color
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // 2. Text (Label)
            Text(
                text = when(label){
                    is Int -> stringResource(id = label)
                    is String -> label
                    else -> ""
                },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2D3243), // Dark grey text
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
//                style = MaterialTheme.typography.bodyLarge
            )

            // 3. Dropdown Arrow
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Color.Gray
            )
        }
    }
}

@Composable
fun ReminderActionButtons(
    onCancel: () -> Unit,      // Cancel dabane par kya ho (Dialog band ho jaye)
    onSetClick: () -> Unit     // Set dabane par kya ho (Alarm schedule ho jaye)
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp) // Dono buttons ke beech jagah
    ) {
        // 1. Cancel Button (Halka Grey/White background)
        Button(
            onClick = onCancel,
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFF5F5F5) // Light grey background
            ),
            shape = RoundedCornerShape(24.dp) // Round shape jaise image mein hai
        ) {
            Text(
                text = stringResource(R.string.cancel),
                color = Color.Black,
                fontWeight = FontWeight.Medium
            )
        }

        // 2. Set Button (Aapka Main Orange color)
        Button(
            onClick = onSetClick,
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF9800) // Perfect Orange
            ),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text(
                text = stringResource(R.string.set),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}