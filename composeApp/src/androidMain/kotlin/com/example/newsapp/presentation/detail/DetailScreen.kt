package com.example.newsapp.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun DetailScreen(url: String) {

    val context = LocalContext.current

    Column(Modifier.padding(16.dp)) {
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }) {
            Text("Open in Browser")
        }
    }
}
