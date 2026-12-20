# Portofolio Web Spring Boot & Pengujian HTTPie

Proyek tugas portofolio pribadi berbasis **Spring Boot**, **Thymeleaf**, dan **REST API** dengan tema UI scrapbook/gingham, navigasi atas (About Me, My Journey, Project, Kontak Saya), animasi CSS/JS, serta peta lokasi Leaflet untuk setiap riwayat pendidikan.

## Cara Menjalankan
1. Pastikan JDK 21 dan Maven terpasang.
2. Periksa aset gambar di `src/main/resources/static/img/` (pada paket ini tersedia `pp1.jpeg`, `PP2.jpeg`, `pp3.jpeg`, dan `pp4.jpeg`)
3. Buka terminal di folder proyek lalu jalankan:
   - `mvn spring-boot:run`
4. Akses `http://localhost:8080` di browser.

## Pengujian HTTPie
```bash
http --print=hb GET :8080/
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1
http POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
http DELETE :8080/api/projects/1
http POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"
http GET :8080/api/projects/999
http POST :8080/api/contact nama="" email="salah" pesan=""
```
## Atribusi:
Bantuan AI (Gemini) digunakan untuk draf dokumentasi dan peninjauan struktur; seluruh pengujian HTTPie dan verifikasi kode dilakukan secara lokal.