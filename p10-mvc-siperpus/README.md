Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan kode seperti semula.
1. Di AplikasiBuku, ganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`. Apa yang
tampil saat aplikasi dibuka, dan kelas mana saja yang perlu diubah?
2. Tambahkan buku berkode PBO-001. Perhatikan isi dialog yang muncul kembali setelah pesan kesalahan.
3. Coba pindahkan pemanggilan dao.hapus ke dalam PanelBuku. Kelas apa yang sekarang harus diimpor oleh
PanelBuku, dan mengapa hal ini melanggar pola MVC?
4. Tambahkan method List<Buku> stokHabis(); pada interface BukuDao. Kelas mana yang langsung gagal
dikompilasi, dan mengapa?
5. Di tab Design PanelBuku, tambahkan tombol Cetak ke tombolPanel tanpa membuat event. Kelas mana yang
perlu diubah agar tombol itu melakukan sesuatu, dan mengapa bukan PanelBuku?
---
Jawab:
1. Data buku kosong, kelas dari `BukuDaoMemori`.
2. `Tidak dapat diproses (judul), kode PBO-001 sudah dipakai buku lain. (isi)` kemudian kembali form `Tambah Buku` dengan isian tadi.
3. `import id.ac.uniska.pbo2.siperpus.dao.BukuDao;` melanggar konsep MVC tadi. Controller tetap di controller, View khusus desain.
4. Kelas `BukuDaoMemori` langsung error karena abstract bertambah 1 dan harus di implementasikan / override agar tidak error compilation.
5. Yang diubah di kelas `BukuController`, terus tambah:
    ```java
    // Ini di PanelBuku.java
    public JButton getCetakButton() {
        return cetakButton;
    } 

    // Ini di BukuController.java
    private void cetak() {
        // Kode cetak...
    }

    view.getCetakButton().addActionListener(e -> cetak());
    ```
    **PanelBuku itu sebagai View jadi nggak bisa langsung implementasi logic, harus di Controller.**

---
Deklarasi penggunaan AI (Claude):
- Meringkas penjelasan Modul.
- Kenapa PanelBuku nggak bisa di drag (ter assign JForm != JPanel).

