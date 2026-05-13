package latihan01farrasakhirioramadhan.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.layout.ContentScale
import com.example.latihan01farrasakhirioramadhan.R

class UIComponents {
    @Preview(showBackground = true)
    @Composable
    fun UIElementsPreview() {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF5F5F5)
        ) {
            ModernInputSection()
        }
    }



    @Composable
    fun ModernInputSection() {
        var fullName by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var nik by remember { mutableStateOf("") }
        var tempatLahir by remember { mutableStateOf("") }

        var alamat by remember { mutableStateOf("") }

        var tanggalLahir by remember { mutableStateOf("") }
        var nomorTelepon by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.man),
                contentDescription = "Foto Profil KTP",
                modifier = Modifier
                    .size(120.dp) // Atur ukuran
                    .padding(bottom = 16.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "Formulir KTP",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Input Nama
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = { Text("Nama Lengkap") },
                placeholder = { Text("Masukkan nama sesuai KTP") },
                leadingIcon = {

                    Icon(imageVector = Icons.Default.Person, contentDescription = "Ikon Orang")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text), // Ini kuncinya
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE),
                    cursorColor = Color(0xFF6200EE)
                )
            )

            // Input Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Alamat Email") },
                placeholder = { Text("contoh@email.com") },
                leadingIcon = {

                    Icon(imageVector = Icons.Default.Email, contentDescription = "Ikon Email")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), // Ini kuncinya
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE)
                )
            )

            // Input NIK (Khusus Angka)
            OutlinedTextField(
                value = nik,
                onValueChange = { if (it.length <= 16) nik = it }, // Validasi max 16 digit
                label = { Text("NIK") },
                placeholder = { Text("Masukkan 16 digit NIK") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Badge, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE)
                )
            )

            // Input Tempat Lahir
            OutlinedTextField(
                value = tempatLahir,
                onValueChange = { tempatLahir = it },
                label = { Text("Tempat Lahir") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.LocationCity, contentDescription = null)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE)
                )
            )

            // Input Tanggal Lahir
            OutlinedTextField(
                value = tanggalLahir,
                onValueChange = { tanggalLahir = it },
                label = { Text("Tanggal Lahir") },
                placeholder = { Text("DD/MM/YYYY") }, // Memberi petunjuk format
                leadingIcon = {
                    Icon(imageVector = Icons.Default.DateRange, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE)
                )
            )

            // Input Nomor Telepon
            OutlinedTextField(
                value = nomorTelepon,
                onValueChange = { nomorTelepon = it },
                label = { Text("Nomor Telepon") },
                placeholder = { Text("08xxxxxxxxxx") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Phone, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), // Keyboard khusus telepon
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE)
                )
            )

            // Input Alamat
            OutlinedTextField(
                value = alamat,
                onValueChange = { alamat = it },
                label = { Text("Alamat Lengkap") },
                placeholder = { Text("Dusun, RT/RW, Desa, Kecamatan") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Home, contentDescription = null)
                },
                minLines = 3, // Agar box otomatis lebih tinggi
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    focusedLabelColor = Color(0xFF6200EE)
                )
            )

            // Tombol Simpan
            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
            ) {
                Text("Simpan Data", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}