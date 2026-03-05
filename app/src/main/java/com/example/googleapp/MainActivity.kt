package com.example.googleapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.googleapp.ui.theme.GoogleAPPTheme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoogleAPPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MapsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@SuppressLint("UnrememberedMutableState")
@Composable
fun MapsScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize()) {
        val itb = LatLng(41.4534225, 2.1837151)
        val cameraPositionState = rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom(itb, 17f)
        }
        GoogleMap(
            modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
                onMapClick = {
                    Log.d("MAP CLICKED", it.toString())
                }, onMapLongClick = {
                Log.d("MAP CLICKED LONG", it.toString())
            }){
                Marker(
                    state = MarkerState(position = itb),
                    title = "ITB",
                    snippet = "Marker at ITB"
                )
            }

    }
}
