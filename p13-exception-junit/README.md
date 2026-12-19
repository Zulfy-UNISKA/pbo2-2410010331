![Hasil unit test](unitest.png)

# Eksperimen

Lakukan satu per satu, jalankan Test, catat test yang gagal beserta pesannya, lalu kembalikan kode.

1. Ubah `DENDA_PER_HARI` menjadi `2000`.
2. Pada `hitungDenda`, ganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI`.
3. Pada `kembalikan`, jadikan pemeriksaan `sudahKembali()` sebagai komentar.
4. Hapus anotasi `@BeforeEach` pada `PeminjamanServiceTest`.

---

# Jawab

## 1. Mengubah `DENDA_PER_HARI` menjadi 2000

```java
    INFO: Peminjaman 1: 2410010001 meminjam PBO-001
    Tests run: 12, Failures: 3, Errors: 0, Skipped: 0, Time elapsed: 0.205 s <<< FAILURE! -- in id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
    id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[3] -- Time elapsed: 0.008 s <<< FAILURE!
    org.opentest4j.AssertionFailedError: expected: <1000> but was: <2000>
Results:

Failures: 
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:130 expected: <1000> but was: <2000>
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:130 expected: <5000> but was: <10000>
  PeminjamanServiceTest.kembaliTerlambatDikenaiDenda:103 expected: <3000> but was: <6000>

Tests run: 12, Failures: 3, Errors: 0, Skipped: 0
```

## 2. Mengganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI`

```java
    Dec 19, 2026 10:23:36 AM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
    INFO: Peminjaman 1: 2410010001 meminjam PBO-001
    Tests run: 12, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.196 s <<< FAILURE! -- in id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
    id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[1] -- Time elapsed: 0.033 s <<< FAILURE!
    org.opentest4j.AssertionFailedError: expected: <0> but was: <-2000>

Results:

Failures: 
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:130 expected: <0> but was: <-2000>

Tests run: 12, Failures: 1, Errors: 0, Skipped: 0
```

## 3. Mengomentari pemeriksaan `sudahKembali()` pada `kembalikan`

```java
    Dec 19, 2026 10:28:19 AM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
    INFO: Peminjaman 1: 2410010001 meminjam PBO-001
    Tests run: 12, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.189 s <<< FAILURE! -- in id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
    id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.kembalikanDuaKaliDitolak -- Time elapsed: 0.013 s <<< FAILURE!
    org.opentest4j.AssertionFailedError: Expected id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException to be thrown, but nothing was thrown.

    Results:

Failures: 
  PeminjamanServiceTest.kembalikanDuaKaliDitolak:112 Expected id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException to be thrown, but nothing was thrown.

Tests run: 12, Failures: 1, Errors: 0, Skipped: 0
```

## 4. Menghapus anotasi `@BeforeEach` pada `PeminjamanServiceTest`

```java
    -------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
Tests run: 12, Failures: 1, Errors: 7, Skipped: 0, Time elapsed: 0.173 s <<< FAILURE! -- in id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.pinjamDitolakJikaMencapaiBatas -- Time elapsed: 0.033 s <<< ERROR!
java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori.tambah(id.ac.uniska.pbo2.siperpus.model.Buku)" because "this.bukuDao" is null
	at id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.pinjamDitolakJikaMencapaiBatas(PeminjamanServiceTest.java:73)

Results:

Failures: 
  PeminjamanServiceTest.pinjamDitolakJikaAnggotaTidakAda:84 Unexpected exception type thrown, expected: <id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException> but was: <java.lang.NullPointerException>
Errors: 
  PeminjamanServiceTest.kembaliTepatWaktu:91 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null
  PeminjamanServiceTest.kembaliTerlambatDikenaiDenda:101 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null
  PeminjamanServiceTest.kembalikanDuaKaliDitolak:110 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null
  PeminjamanServiceTest.pinjamDitolakJikaMencapaiBatas:73 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori.tambah(id.ac.uniska.pbo2.siperpus.model.Buku)" because "this.bukuDao" is null
  PeminjamanServiceTest.pinjamDitolakJikaStokHabis:64 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Buku.denganStok(int)" because "this.buku" is null
  PeminjamanServiceTest.pinjamMengurangiStokDanMenetapkanJatuhTempo:55 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null
  PeminjamanServiceTest.tanggalKembaliSebelumPinjamDitolak:120 NullPointer Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null


Tests run: 12, Failures: 1, Errors: 7, Skipped: 0
```

---

# Deklarasi AI

- Pembuatan Test function perpanjang, cara buat folder package test manual, dan memformat README agar rapi.