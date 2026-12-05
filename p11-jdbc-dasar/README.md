CRUDBukuKonsol:

![Gambar CRUDBukuKonsol](https://github.com/Zulfy-UNISKA/pbo2-2410010331/blob/main/p11-jdbc-dasar/doksiliCRUDBukuKonsol.png?raw=true)


---
Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan seperti semula.
1. Klik Stop di Laragon, lalu jalankan UjiKoneksi. Pesan apa yang muncul?
2. Ganti nama config.properties menjadi config.txt, lalu jalankan UjiKoneksi. Exception apa yang terjadi
dan dari method mana?
3. Di CrudBukuKonsol, ubah kode PBO-101 menjadi PBO-001. Mengapa INSERT ditolak? Constraint apa yang
bekerja?
4. Di method cariJudul, apa yang terjadi jika baris ps.setString(1, "%" + kata + "%") dihapus?
---
Jawab:
1. Muncul:
    > Koneksi gagal: Communications link failure
        <br><br>The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
2. Exception in thread "main" java.lang.IllegalStateException: File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.
    Dari method  `private static Properties bacaKonfigurasi()`
3. Insert ditolak karena dianggap **duplicate key**, java.sql.SQLIntegrityConstraintViolationException Duplicate entry 'PBO-001' for key 'buku.kode'
4. Exception in thread "main" java.sql.SQLException: No value specified for parameter 1<br>
    Karena menggunakan PreparedStatement, perlu parameter dan kalo tidak di specify, program bakal error dan meminta parameter % dari sebanyak buah yang dipasang.


Deklarasi penggunaan AI:
- Seingat saya tidak ada.