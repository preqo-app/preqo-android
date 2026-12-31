package com.preqo.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.preqo.app.R

@Composable
fun SplashScreen() {
    Column(
        modifier = Modifier.fillMaxSize().background(Navy),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(painterResource(R.drawable.ic_q), contentDescription = null, modifier = Modifier.size(200.dp))
        Text(stringResource(R.string.app_name), color = Cream, fontSize = 44.sp, fontWeight = FontWeight.Bold)
        Text(stringResource(R.string.tagline), color = Cream, fontSize = 16.sp)
    }
}
