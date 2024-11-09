package com.guri.guridynamicicon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.gson.Gson
import com.guri.guridynamicicon.remoteconfig.RemoteConfigImpl
import com.guri.guridynamicicon.ui.theme.GuriDynamicIconTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GuriDynamicIconTheme {
                val remoteConfigImpl = RemoteConfigImpl(Gson())
                remoteConfigImpl.getIconValue()
                Scaffold {
                    Column(modifier = Modifier.padding(it)) {
                        Text(
                            modifier = Modifier
                                .fillMaxSize()
                                .align(Alignment.CenterHorizontally)
                                .padding(it),
                            text = "Gurdeep Icon Value from Firebase Remote Config: ${remoteConfigImpl.getIconValue()}"
                        )
                    }
                }
            }
        }
    }
}