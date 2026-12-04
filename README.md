# TernakKU - Aplikasi Manajemen Peternakan

TernakKU adalah aplikasi Android berbasis Kotlin dan Jetpack Compose yang mengintegrasikan RESTful API Node.js/Express dan MySQL dengan arsitektur MVVM (Model-View-ViewModel).

## Fitur Utama
1. **Autentikasi (Login & Register)**: Mengamankan komunikasi data menggunakan JSON Web Token (JWT) Bearer Token.
2. **Katalog Hewan (CRUDS)**:
   - **Create**: Menambah data hewan baru (nama, jenis, tanggal lahir, harga, status).
   - **Read**: Menampilkan daftar katalog hewan dan detail informasi hewan.
   - **Update**: Mengedit data hewan yang sudah ada.
   - **Delete**: Menghapus data hewan dengan dialog konfirmasi (*AlertDialog*).
3. **Format Rupiah**: Pemformatan mata uang otomatis pada harga hewan (contoh: `Rp 15.000.000`).

## Screenshot Aplikasi

### Halaman Login
![Login Screen](screenshots/login.png)

## Konfigurasi Backend & Koneksi
- Backend API berjalan di port `3000`.
- URL Emulator Android: `http://10.0.2.2:3000/api/v1`
- Database: MySQL (`ternak`)
