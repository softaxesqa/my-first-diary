package com.example.myfirstdiary.utils

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@Composable
fun DeleteNoteDialog(
    onDismiss: () -> Unit,
    onMoveToTrash: () -> Unit,
    onDeletePermanently: () -> Unit
) {
    val context = LocalContext.current
    val appOrange = Color(0xFFFF9800) // Theme color
    val poppinsFont = Poppins // Apni Poppins font define karein, for example FontFamily(Font(R.font.poppins_regular))

    AlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
        shape = RoundedCornerShape(20.dp), // More modern, smoother corner radius
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.padding(24.dp),
        title = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.delete_note),
                        fontFamily = Poppins,
                        fontWeight = FontWeight.Normal,
                        color = appOrange,
                        fontSize = 18.sp
                    )

                    // Close Icon Button
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.Gray.copy(alpha = 0.6f),
                            modifier = Modifier.size(20.dp) // Bareek icon
                        )
                    }
                }

                Text(
                    text = stringResource(R.string.are_you_sure_you_want_to_delete_this_note),
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Light,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Start,
                    lineHeight = 18.sp, // Isay kam karne se lines qareeb aa jayengi
                    modifier = Modifier.fillMaxWidth()
                )

            }
        },
        confirmButton = {
            Column(
                modifier = Modifier
                    .fillMaxWidth().padding(top = 16.dp),
                // Column fills the dialog width
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // --- Primary (Danger) Action: Full Width ---
                Button(
                    onClick = onDeletePermanently,
                    modifier = Modifier
                        .fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = appOrange, // Danger action now primary theme color
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(0.dp), // Extra inner space khatam
                    elevation = ButtonDefaults.buttonElevation(0.dp)// Smoother corners for modern feel
                ) {
                    Text(
                        text = stringResource(R.string.delete_permanently),
                        fontFamily = poppinsFont,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center,
                        fontSize = 16.sp
                    )
                }
                Spacer(modifier = Modifier.height(12.dp)) // Space between buttons

                OutlinedButton(
                    onClick = onMoveToTrash,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    contentPadding = PaddingValues(0.dp),
                    border = BorderStroke(1.5.dp, appOrange), // Orange border
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(
                        text = stringResource(R.string.move_to_trash),
                        fontFamily = poppinsFont,
                        color = appOrange, // Orange text
                        fontWeight = FontWeight.Normal,
                                fontSize = 16.sp,
                    )
                }
            }
        }
    )
}
@Preview
@Composable
fun D() {
    DeleteNoteDialog({},{},{})
}