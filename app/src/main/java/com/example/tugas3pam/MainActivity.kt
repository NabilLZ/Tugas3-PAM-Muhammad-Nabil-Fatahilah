package com.example.tugas3pam // Pastikan ini sesuai dengan nama paket Anda

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.DatePicker
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Mengatur konten Activity untuk menggunakan Jetpack Compose
        setContent {
            // MaterialTheme adalah tema dasar untuk aplikasi Compose
            MaterialTheme {
                RegistrationScreen()
            }
        }
    }
}

@Composable
fun RegistrationScreen() {
    // State untuk menyimpan nilai dari setiap input field
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var tglLahir by remember { mutableStateOf("") }
    val context = LocalContext.current

    // Column menata elemen secara vertikal
    Column(
        modifier = Modifier
            .fillMaxSize() // Mengisi seluruh layar
            .padding(16.dp), // Memberi jarak dari tepi layar
        horizontalAlignment = Alignment.CenterHorizontally // Menata elemen ke tengah secara horizontal
    ) {
        // Bagian Header untuk menampilkan NIM dan Nama
        Text(
            text = "NIM: 235150401111063", // <-- GANTI DENGAN NIM ANDA
            fontSize = 18.sp,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = "Nama: Muhammad Nabil Fathilah", // <-- GANTI DENGAN NAMA ANDA
            fontSize = 18.sp,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(32.dp)) // Memberi jarak vertikal

        // Judul Form
        Text(
            text = "Halaman Registrasi",
            fontSize = 24.sp,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Input field untuk NIM
        OutlinedTextField(
            value = nim,
            onValueChange = { nim = it },
            label = { Text("NIM") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Input field untuk Nama Lengkap
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Input field untuk Email
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Logika untuk menampilkan Date Picker ---
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            context,
            { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
                tglLahir = "$dayOfMonth/${month + 1}/$year"
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Input field untuk Tanggal Lahir (hanya bisa diisi dari Date Picker)
        OutlinedTextField(
            value = tglLahir,
            onValueChange = {},
            label = { Text("Tanggal Lahir") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true, // Membuat field tidak bisa diketik manual
            trailingIcon = {
                Button(onClick = { datePickerDialog.show() }) {
                    Text("Pilih")
                }
            }
        )
        // -----------------------------------------

        Spacer(modifier = Modifier.height(32.dp))

        // Tombol Daftar
        Button(
            onClick = {
                // Logika sederhana saat tombol diklik
                Toast.makeText(context, "Data $nama berhasil didaftarkan!", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(text = "DAFTAR", fontSize = 18.sp)
        }
    }
}