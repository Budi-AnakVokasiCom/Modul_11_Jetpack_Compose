package com.example.modul11jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.modul11jetpackcompose.ui.theme.Modul11JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Modul11JetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ClickerApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ClickerApp(modifier: Modifier = Modifier) {
    // 'remember' dan 'mutableStateOf' digunakan untuk menyimpan state atau data yang bisa berubah.
    // Setiap kali nilai 'count' berubah, Composable akan di-recompose (digambar ulang).
    var count by remember { mutableStateOf(0) }

    Column(
        // 'modifier' digunakan untuk mengatur tata letak dan tampilan dari Composable.
        modifier = modifier.fillMaxSize(),
        // 'verticalArrangement' dan 'horizontalAlignment' untuk menempatkan konten di tengah layar.
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Menampilkan nilai 'count' saat ini.
        Text(
            text = "$count",
            fontSize = 48.sp // Mengatur ukuran font.
        )
        // Memberi jarak vertikal antara Text dan Button.
        Spacer(modifier = Modifier.height(16.dp))
        // Membuat sebuah tombol.
        Button(
            // 'onClick' adalah aksi yang dijalankan saat tombol diklik.
            // Dalam kasus ini, kita menambah nilai 'count' sebanyak 1.
            onClick = { count++ }
        ) {
            Text(text = "Tambah")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClickerAppPreview() {
    Modul11JetpackComposeTheme {
        ClickerApp()
    }
}
