# TernakKU - Aplikasi Manajemen Peternakan

TernakKU adalah aplikasi mobile berbasis Android (Kotlin & Jetpack Compose) yang terintegrasi dengan RESTful API backend berbasis Node.js, Express, dan MySQL. Aplikasi ini dirancang untuk mendigitalisasi operasional manajemen peternakan dengan menerapkan protokol keamanan industri menggunakan JSON Web Token (JWT) dan arsitektur **Model-View-ViewModel (MVVM)**.

---

## 🚀 Fitur Utama
1. **Autentikasi Pengguna**: Fitur Registrasi akun baru dan Login aman yang menghasilkan JWT Bearer Token untuk otorisasi akses data.
2. **Manajemen Katalog Hewan (CRUDS)**:
   - **Create**: Menambahkan data hewan baru (Nama, Jenis, Tanggal Lahir, Harga, Status).
   - **Read**: Menampilkan daftar seluruh hewan ternak dalam bentuk kartu (*Card*) interaktif serta melihat detail informasi hewan.
   - **Update**: Memperbarui atau mengedit informasi data hewan.
   - **Delete**: Menghapus data hewan dengan dialog konfirmasi (*AlertDialog*) untuk mencegah kesalahan pengguna.
3. **Format Mata Uang Rupiah**: Otomatis memformat angka harga ke dalam format mata uang Rupiah standar (contoh: `Rp 15.000.000`).

---

## 🛠️ Teknologi yang Digunakan

### **Mobile App (Android)**
- **Bahasa**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3
- **Arsitektur**: MVVM (Model-View-ViewModel)
- **Navigasi**: Jetpack Navigation Compose
- **Networking**: Retrofit 2, Gson Converter, OkHttp3 Logging Interceptor
- **Asinkronus**: Kotlin Coroutines & Flow

### **Backend API**
- **Runtime**: Node.js
- **Framework**: Express.js
- **Database**: MySQL & Sequelize ORM
- **Keamanan**: JSON Web Token (JWT), bcrypt

---

## 🏛️ Arsitektur MVVM
Aplikasi ini memisahkan concern ke dalam 3 lapisan utama:
1. **Model**: Berisi struktur data (`AuthModels.kt`, `HewanModels.kt`) dan logika komunikasi jaringan (`ApiService.kt`, `RetrofitClient.kt`).
2. **ViewModel**: (`AuthViewModel.kt`, `HewanViewModel.kt`) Mengelola state UI secara reaktif menggunakan Compose State dan lifecycle-aware coroutine scope untuk memproses request API dari backend.
3. **View**: (`LoginScreen.kt`, `RegisterScreen.kt`, `DashboardScreen.kt`, `AddEditHewanScreen.kt`, `DetailHewanScreen.kt`) Antarmuka deklaratif berbasis Jetpack Compose yang berinteraksi langsung dengan pengguna.

---

## 📂 Struktur Folder Proyek Android
```text
com.example.ternakku/
│
├── data/
│   ├── AuthModels.kt        # Data model untuk Login, Register, & User DTO
│   └── HewanModels.kt       # Data model untuk Katalog Hewan & Response API
│
├── network/
│   ├── ApiService.kt        # Interface endpoint Retrofit (Auth & Hewan)
│   ├── AuthInterceptor.kt   # Interceptor untuk menyisipkan JWT Bearer Token
│   ├── RetrofitClient.kt    # Konfigurasi instance Retrofit & OkHttpClient
│   └── SessionManager.kt    # Penyimpanan token sesi pengguna aktif
│
├── ui/
│   ├── theme/               # Tema Material 3, Warna, dan Tipografi
│   ├── AddEditHewanScreen.kt# Form tambah dan edit data hewan
│   ├── DashboardScreen.kt   # Halaman utama katalog hewan ternak
│   ├── DetailHewanScreen.kt # Halaman detail hewan dengan opsi edit & hapus
│   ├── LoginScreen.kt       # Halaman login pengguna
│   ├── RegisterScreen.kt    # Halaman registrasi akun baru
│   └── Screen.kt            # Definisi route navigasi Compose
│
├── util/
│   └── FormatUtils.kt       # Fungsi pembantu format mata uang Rupiah
│
└── viewmodel/
    ├── AuthViewModel.kt     # ViewModel untuk proses autentikasi
    └── HewanViewModel.kt    # ViewModel untuk manajemen CRUD hewan
```

---

## 🔌 Daftar Endpoint API Backend
Base URL Emulator: `http://10.0.2.2:3000/api/v1`

| Method | Endpoint | Deskripsi | Auth Required |
| :--- | :--- | :--- | :--- |
| **POST** | `/auth/register` | Mendaftarkan akun pengguna baru | Tidak |
| **POST** | `/auth/login` | Login pengguna & mendapatkan JWT token | Tidak |
| **GET** | `/hewan` | Mengambil seluruh data katalog hewan | Ya (Bearer Token) |
| **GET** | `/hewan/:id` | Mengambil detail hewan berdasarkan ID | Ya (Bearer Token) |
| **POST** | `/hewan` | Menambahkan data hewan baru | Ya (Bearer Token) |
| **PUT** | `/hewan/:id` | Mengubah data hewan berdasarkan ID | Ya (Bearer Token) |
| **DELETE** | `/hewan/:id` | Menghapus data hewan berdasarkan ID | Ya (Bearer Token) |

---

## ⚙️ Panduan Menjalankan Proyek

### **1. Menjalankan Backend Node.js & MySQL**
1. Pastikan MySQL sudah berjalan dan buat database baru dengan nama `ternak`.
2. Masuk ke direktori backend (`ternak-be`) di luar proyek Android.
3. Install dependencies:
   ```bash
   npm install
   ```
4. Sesuaikan konfigurasi file `.env` (koneksi database dan `JWT_SECRET`).
5. Jalankan server backend:
   ```bash
   npm run dev
   ```
   *Server akan berjalan di `http://localhost:3000`.*

### **2. Menjalankan Aplikasi Android**
1. Buka folder proyek Android **TernakKU** di Android Studio.
2. Lakukan **Gradle Sync** untuk mengunduh seluruh dependensi (`Retrofit`, `Compose`, dll).
3. Pastikan emulator Android (API 24+) terhubung.
4. Jalankan aplikasi (Run `app`). Aplikasi akan terhubung ke backend melalui `http://10.0.2.2:3000/api/v1`.

---

## 📱 Screenshot Aplikasi

Berikut adalah dokumentasi tampilan antar-muka dari aplikasi **TernakKU**:

### 1. Halaman Register
<img width="1917" height="1078" alt="Screenshot 2026-12-05 203658" src="https://github.com/user-attachments/assets/5ff0efc6-32a4-4ef0-ae82-53b2ff8e6095" />


### 2. Halaman Login
Halaman untuk masuk ke dalam aplikasi menggunakan email dan password terdaftar.
<img width="1917" height="1078" alt="Screenshot 2026-12-05 051746" src="https://github.com/user-attachments/assets/148400d0-78fe-4b8d-9216-3114d038f874" />

### 3. Dashboard / Katalog Hewan
Halaman utama yang menampilkan daftar seluruh hewan ternak beserta status dan harga terformat Rupiah.
<img width="1867" height="1056" alt="Screenshot 2026-12-05 051824" src="https://github.com/user-attachments/assets/716a0097-b8f3-48af-8833-f520401898f2" />
<img width="1917" height="1078" alt="Screenshot 2026-12-05 052000" src="https://github.com/user-attachments/assets/1fa0fdd8-cb82-4854-94af-9a35ff426f7a" />

### 4. Tambah Hewan
Formulir untuk menambahkan data hewan baru ke dalam katalog peternakan.
<img width="1917" height="1078" alt="Screenshot 2026-12-05 051951" src="https://github.com/user-attachments/assets/1cbb5a92-ed68-4cab-93d1-bf8c8e7280d9" />

### 5. Detail Hewan
<img width="1917" height="1078" alt="Screenshot 2026-12-05 052010" src="https://github.com/user-attachments/assets/be0584c3-06a8-458c-a8bf-3a1ea3de1f9d" />

### 6. Edit Hewan
Formulir untuk memperbarui atau mengedit informasi data hewan.
<img width="1917" height="1078" alt="Screenshot 2026-12-05 052026" src="https://github.com/user-attachments/assets/e33e349f-d4a5-4198-838d-ecc96215309c" />

### 7. Hapus hewan
<img width="1917" height="1078" alt="Screenshot 2026-12-05 052449" src="https://github.com/user-attachments/assets/56461a41-0660-4472-afbb-50f0bfcecd0c" />
