# BookSpace 📚

**BookSpace — Your Library, Your Knowledge**

BookSpace adalah aplikasi perpustakaan sederhana berbasis Android yang dikembangkan menggunakan Java dan XML. Aplikasi ini dibuat sebagai implementasi materi pembelajaran Android, khususnya penggunaan Activity, Intent, Fragment, RecyclerView, dan interaksi pengguna.

Aplikasi ini memiliki dua jenis pengguna, yaitu Admin dan User, dengan hak akses yang berbeda.

## ✨ Fitur Aplikasi

### 1. Splash Screen
- Menampilkan identitas aplikasi saat pertama kali dijalankan.
- Berpindah otomatis ke halaman Login setelah beberapa detik.

### 2. Login
- Login menggunakan username dan password.
- Memiliki pilihan status Admin dan User.
- Validasi berdasarkan akun demo yang tersedia.

### 3. Register
- Menyediakan halaman pendaftaran pengguna.
- Memiliki navigasi kembali ke halaman Login.

### 4. Dashboard
- Menampilkan informasi pengguna yang sedang login.
- Menyediakan tiga menu utama: Beranda, Katalog, dan Profil.
- Menampilkan informasi sesuai hak akses pengguna.

### 5. Katalog Buku
- Menampilkan daftar koleksi buku.
- Menampilkan informasi judul, penulis, kategori, tahun terbit, dan status buku.
- Admin dapat menambah, mengubah, dan menghapus data buku.
- User hanya dapat melihat katalog buku.

### 6. Profil
- Menampilkan informasi username dan status pengguna.
- Menampilkan informasi hak akses.
- Menyediakan fitur Logout.

## 👤 Akun Demo

Gunakan akun berikut untuk mencoba aplikasi:

| Role | Username | Password |
|---|---|---|
| Admin | admin | admin123 |
| User | user | user123 |

## 🛠️ Teknologi yang Digunakan

- Java
- XML
- Android Studio Koala
- Android SDK
- AndroidX
- Material Components
- RecyclerView

## 📂 Struktur Project

```text
app/
└── src/
    └── main/
        ├── java/com/example/bookspace/
        │   ├── activities/
        │   ├── fragments/
        │   ├── adapters/
        │   └── models/
        ├── res/
        │   ├── drawable/
        │   ├── layout/
        │   ├── menu/
        │   └── values/
        └── AndroidManifest.xml
```

## 🚀 Cara Menjalankan Aplikasi

1. Clone repository:

   ```bash
   git clone https://github.com/USERNAME/BookSpace.git
   ```

2. Buka Android Studio.
3. Pilih **Open** dan arahkan ke folder project BookSpace.
4. Tunggu proses Gradle Sync selesai.
5. Jalankan aplikasi menggunakan Android Emulator atau perangkat Android.

Sesuaikan `USERNAME` dengan username GitHub pemilik repository.

## 📝 Catatan

- Aplikasi menggunakan data buku dummy yang disimpan secara lokal selama aplikasi berjalan.
- Belum menggunakan database maupun backend.
- Fitur login menggunakan akun demo untuk keperluan simulasi.
- Fitur Register masih berupa tampilan antarmuka dan belum terhubung dengan proses penyimpanan akun.

## 👨‍💻 Pengembangan

Project ini dibuat untuk memenuhi tugas mata kuliah Pengembangan Aplikasi Android dengan menerapkan materi pembelajaran dari pertemuan 1 sampai 5.

**BookSpace — Your Library, Your Knowledge.**