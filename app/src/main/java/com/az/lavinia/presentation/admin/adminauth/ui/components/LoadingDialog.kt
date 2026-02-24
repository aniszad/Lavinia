package com.az.lavinia.presentation.admin.adminauth.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.az.lavinia.ui.theme.YellowAccent

@Composable
fun LoadingDialog(showDialog: Boolean, onDismiss: () -> Unit) {
    if (showDialog) {
        Dialog(
            onDismissRequest = onDismiss,
            properties = DialogProperties(
                dismissOnBackPress = false,
                dismissOnClickOutside = false,
            )
        ) {
            Box(
                modifier = Modifier.wrapContentSize(align = Alignment.Center)
            ) {
                CircularProgressIndicator(
                    color = YellowAccent,
                    strokeWidth = 2.dp,
                    trackColor = Color.Transparent,

                )
            }
        }
    }
}