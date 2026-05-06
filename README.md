# Panduan Latihan 01: Android Studio & Jetpack Compose

Dokumentasi ini berisi langkah-langkah mulai dari instalasi Android Studio, inisialisasi proyek, hingga pembuatan komponen `Greeting` dengan tambahan variabel `address` dan menampilkannya di jendela Preview.

## 1. Instalasi Android Studio

1. **Unduh Installer**: Kunjungi situs resmi Android Studio di [developer.android.com/studio](https://developer.android.com/studio) dan unduh versi terbaru sesuai sistem operasi Anda (Windows).
2. **Jalankan Installer**: Buka file `.exe` yang telah diunduh.
3. **Pilih Komponen**: Pada tahap instalasi, pastikan Anda mencentang **Android SDK**, **Android SDK Platform**, dan **Android Virtual Device (AVD)**.
4. **Selesaikan Instalasi**: Ikuti instruksi di layar (klik *Next* hingga selesai), kemudian buka Android Studio. Pada peluncuran pertama, Android Studio akan mengunduh beberapa komponen SDK tambahan. Tunggu hingga proses ini selesai.

## 2. Inisialisasi Proyek Baru

1. Buka Android Studio.
2. Klik tombol **New Project**.
3. Pada jendela pemilihan *template*, pilih **Empty Activity** (ikon dengan logo Compose), lalu klik **Next**.
4. Isi detail proyek:
   * **Name**: `Latihan01` (atau sesuai nama proyek Anda)
   * **Package name**: `com.example.latihan01`
   * **Save location**: Lokasi tempat Anda menyimpan proyek ini.
   * **Minimum SDK**: Pilih **API 24** (atau sesuai rekomendasi/kebutuhan Anda).
   * **Build configuration language**: Disarankan memilih **Kotlin DSL (build.gradle.kts)**.
5. Klik **Finish**. Android Studio akan membuka jendela proyek baru dan memulai proses sinkronisasi Gradle. Tunggu hingga bar proses (di bagian bawah layar) selesai dan tidak ada *loading* yang berjalan.

## 3. Pembuatan Greetings dengan Penambahan Variable Address

Setelah sinkronisasi Gradle berhasil, buka file utama proyek Anda, yaitu `MainActivity.kt`. File ini biasanya berada di dalam *folder* `app/src/main/java/com/example/latihan01/MainActivity.kt`.

Kita akan memodifikasi fungsi `@Composable fun Greeting` yang sudah ada secara *default*, dengan menambahkan parameter baru yaitu `address`.

Berikut adalah contoh modifikasi kode pada `MainActivity.kt`:

```kotlin
package com.example.latihan01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.latihan01.ui.theme.Latihan01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Latihan01Theme {
                // Surface container yang menggunakan warna background dari tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Panggil fungsi Greeting dan masukkan nilai untuk name dan address
                    Greeting(name = "Farras", address = "Jakarta")
                }
            }
        }
    }
}

// Tambahkan parameter address bertipe String
@Composable
fun Greeting(name: String, address: String, modifier: Modifier = Modifier) {
    // Menggunakan Column agar teks tersusun ke bawah
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Hello $name!"
        )
        Text(
            text = "Your address is $address" // Menampilkan alamat
        )
    }
}

// Fungsi ini digunakan untuk melihat Preview di Android Studio
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Latihan01Theme {
        // Panggil fungsi Greeting pada Preview juga
        Greeting(name = "Farras", address = "Jakarta")
    }
}
```

## 4. Melihat Preview

Untuk melihat hasil kode *UI* yang telah dibuat tanpa harus menjalankan aplikasi ke *emulator* atau perangkat fisik, Anda bisa menggunakan fitur **Preview** di Android Studio:

1. Perhatikan jendela *editor* tempat Anda menulis kode `MainActivity.kt`.
2. Di pojok kanan atas jendela *editor* kode tersebut, terdapat tiga pilihan mode tampilan: **Code**, **Split**, dan **Design**.
3. Klik pada opsi **Split**.
4. Jendela Android Studio akan terbagi dua; sebelah kiri menampilkan kode, dan sebelah kanan menampilkan area *Preview*.
5. Di area sebelah kanan, Anda akan melihat tampilan dari fungsi `GreetingPreview`. Jika *Preview* tidak langsung muncul, klik opsi **Build & Refresh** pada panel *Preview* tersebut.
6. Anda akan melihat kotak putih dengan dua baris tulisan:
   * `Hello Farras!`
   * `Your address is Jakarta`

Dengan melihat teks tersebut pada layar *Preview*, maka pembuatan komponen `Greeting` dengan variabel tambahan sudah berhasil.
