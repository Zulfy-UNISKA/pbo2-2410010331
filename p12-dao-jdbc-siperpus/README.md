Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan seperti semula.
1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.
2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?
3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.
4. Di HeidiSQL, jalankan UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001',
lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?
5. Ganti kembali new BukuDaoJdbc() menjadi BukuDaoMemori.denganContoh(). Apakah aplikasi masih
berjalan saat MySQL mati?
---
Jawab:
1. Untuk pertemuan 10 data nya tidak tersimpan di database / hilang saat progam dimatikan, sedangkan pertemuan 12 sudah masuk database dan saat program dijalankan lagi data masih ada yang diinputkan tadi.
2. `Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman.` ini udah ke constraint dan kalo dihapus batalkan.
    ```java
        @Override
        public void hapus(int id) {
            try (Connection conn = Database.buka(); PreparedStatement ps = conn.prepareStatement("DELETE FROM buku WHERE id = ?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (SQLIntegrityConstraintViolationException e) {
                // Ditolak foreign key: buku masih dipakai tabel peminjaman
                throw new DataAksesException(
                        "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman.", e);
            } catch (SQLException e) {
                throw new DataAksesException("Buku gagal dihapus.", e);
            }
        }
    ```
3. `Detail: Communication link failure`, karena program tidak bisa menghubungi database untuk mencari data. Dan saat database dinyalakan lagi, program bisa memfilter karena database (MySQL) sudah hidup kembali.
4. Karena saat menekan button `Cari` dia akan query
    ```java
        @Override
        public List<Buku> cari(String kataKunci) {
            String pola = "%" + kataKunci + "%";
            return query(SELECT + " WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ? ORDER BY kode",
                    pola, pola, pola);
        }
    ```
    dan akan refresh lagi update table ke uptodate data.

5. Ya masih berjalan karena memakai data offline (dummy) dan masuk List[] jadi bisa CRUD offline tanpa laragon.
---
Deklarasi penggunaan AI (Claude):
- Cara Copy project P10 ke P12