package com.example.latihan01farrasakhirioramadhan

import android.os.Bundle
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
import com.example.latihan01farrasakhirioramadhan.ui.theme.LATIHAN01FARRASAKHIRIORAMADHANTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LATIHAN01FARRASAKHIRIORAMADHANTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Farras Akhirio Ramadhan",
                        address = "Pondok Melati, Bekasi",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, address: String, modifier: Modifier = Modifier) {
    // Gunakan Column agar teks nama dan alamat berurutan ke bawah
    Column(modifier = modifier) {
        Text(text = "Halo, nama saya $name")
        Text(text = "Saya tinggal di daerah $address")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LATIHAN01FARRASAKHIRIORAMADHANTheme {
        Greeting("Farras Akhirio Ramadhan", "Pondok Melati, Bekasi")
    }
}