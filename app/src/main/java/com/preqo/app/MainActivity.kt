package com.preqo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.preqo.app.ui.HomeScreen
import com.preqo.app.ui.NameScreen
import com.preqo.app.ui.PreqoTheme
import com.preqo.app.ui.SplashScreen
import java.time.LocalDateTime
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    // Refreshed every time the app comes to the front, so the greeting stays right.
    private var now by mutableStateOf(LocalDateTime.now())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val store = NameStore(this)
        setContent {
            PreqoTheme {
                var splashDone by rememberSaveable { mutableStateOf(false) }
                var editing by rememberSaveable { mutableStateOf(false) }
                var name by remember { mutableStateOf(store.load()) }

                LaunchedEffect(Unit) {
                    if (!splashDone) {
                        delay(1200)
                        splashDone = true
                    }
                }

                when {
                    !splashDone -> SplashScreen()
                    name.isEmpty() || editing -> {
                        BackHandler(enabled = editing) { editing = false }
                        NameScreen(initialName = name) { newName ->
                            store.save(newName)
                            name = newName
                            editing = false
                        }
                    }
                    else -> HomeScreen(name = name, now = now, onChangeName = { editing = true })
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        now = LocalDateTime.now()
    }
}
