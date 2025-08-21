# MDP Books App (Jetpack Compose)

Aplikasi ujian **Mobile Device Programming** menggunakan **Jetpack Compose** dengan fitur **Registrasi & Login** dan **CRUD Buku**.

## Cara Menjalankan
1. Buka Android Studio -> *Open* -> pilih folder `MDP-Books-App`.
2. Pastikan **Gradle JDK = 17** (Settings -> Build Tools -> Gradle -> Gradle JDK).
3. Jalankan pada emulator/device.
4. Daftar akun terlebih dahulu, lalu login.
5. Tambah/Edit/Hapus buku pada halaman utama.

## Versi Build
- AGP 8.4.1
- Kotlin 1.9.24
- Compose BOM 2024.06.00
- Room 2.6.1
- Min SDK 24, Target 34

## Catatan
- Password disimpan dengan hash sederhana (untuk keperluan lokal/dummy).
- Data disimpan lokal Room (tidak online).

## Bundle (.aab)
`Build` -> `Build Bundle(s) / APK(s)` -> `Build Bundle(s)`.
