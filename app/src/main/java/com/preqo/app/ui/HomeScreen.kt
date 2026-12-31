package com.preqo.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.preqo.app.R
import com.preqo.app.greetingFor
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(name: String, now: LocalDateTime, onChangeName: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            now.format(DateTimeFormatter.ofPattern("EEEE, d MMMM", Locale.ENGLISH)),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text("${greetingFor(now.hour)}, $name", color = Navy, style = MaterialTheme.typography.headlineMedium)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Navy, RoundedCornerShape(20.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(stringResource(R.string.today_label), color = Coral, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text(stringResource(R.string.empty_title), color = Cream, fontSize = 22.sp)
            Text(stringResource(R.string.empty_body), color = Cream)
        }
        TextButton(onClick = onChangeName, modifier = Modifier.heightIn(min = 48.dp)) {
            Text(stringResource(R.string.change_name))
        }
    }
}
