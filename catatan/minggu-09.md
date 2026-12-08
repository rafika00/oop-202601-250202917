# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya menambahkan validasi perpindahan status peminjaman sesuai aturan bisnis dan memastikan status tidak berubah jika perpindahan ditolak. Saya juga melengkapi pesan exception, pemeriksaan bentrok dan kuota saat pengajuan, serta tes untuk aturan kuota dan jadwal yang saya pilih.

## Keputusan desain
Peminjaman berstatus DIAJUKAN tidak dihitung dalam kuota karena kuota hanya menghitung DISETUJUI atau DIPINJAM. Peminjaman berstatus DITOLAK dan DIBATALKAN tidak lagi menahan jadwal, sedangkan DIAJUKAN tetap menahan slot sampai diputuskan. Rinciannya ada di `docs/asumsi.md` bagian A-07.

## Kendala
Pemeriksaan kuota perlu menghitung hanya laptop aktif milik peminjam yang sama, bukan semua peminjaman atau aset lain. Saya membatasi hitungan berdasarkan ID peminjam, jenis aset laptop, dan status DISETUJUI atau DIPINJAM.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Implementasi `Peminjaman.ubahStatus()`, `JadwalPeminjaman.ajukan()`, konstruktor exception, dan tes keputusan pada `StatusdanKuotaTest`.
- Prompt utama: Bantu meninjau dan menyesuaikan implementasi minggu09 dengan aturan bisnis yang sudah ada, tanpa menambahkan hal di luar tugas.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memilih agar DIAJUKAN tidak dihitung dalam kuota serta DITOLAK dan DIBATALKAN tidak menahan jadwal, lalu mencatat alasan dan mengujinya.
- Satu hal yang saya pahami lebih baik sekarang: Validasi perlu dilakukan sebelum status atau daftar jadwal diubah supaya kegagalan tidak meninggalkan keadaan objek yang setengah berubah.

## Hasil Pengujian

```
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> mvn -B -ntp test "-Dgroups=week9"
[INFO] Scanning for projects...
[INFO] Loaded 24809 auto-discovered prefixes for remote repository central (prefixes-central.txt)
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Build Order:
[INFO] 
[INFO] Aset-Pinjam (OOP 202601)                                           [pom]
[INFO] Aset-Pinjam Core (minggu 1-11)                                     [jar]
[INFO] Aset-Pinjam API (minggu 12-15)                                     [jar]
[INFO] 
[INFO] --------------------< id.ac.upb:asetpinjam-parent >---------------------
[INFO] Building Aset-Pinjam (OOP 202601) 0.1.0                            [1/3]
[INFO]   from pom.xml
[INFO] --------------------------------[ pom ]---------------------------------
[INFO] 
[INFO] ---------------------< id.ac.upb:asetpinjam-core >----------------------
[INFO] Building Aset-Pinjam Core (minggu 1-11) 0.1.0                      [2/3]
[INFO]   from core\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] Loaded 64 auto-discovered prefixes for remote repository apache.snapshots (prefixes-apache.snapshots.txt)
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ asetpinjam-core ---
[INFO] Copying 0 resource from src\main\resources to target\classes
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.14.1:compile (default-compile) @ asetpinjam-core ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ asetpinjam-core ---
[INFO] skip non existing resourceDirectory D:\#Semester 3\Object Oriented Programming\oop-202601-250202917\core\src\test\resources
[INFO] 
[INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ asetpinjam-core ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- surefire:3.5.6:test (default-test) @ asetpinjam-core ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running id.ac.upb.asetpinjam.mahasiswa.StatusdanKuotaTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.091 s -- in id.ac.upb.asetpinjam.mahasiswa.StatusdanKuotaTest
[INFO] Running id.ac.upb.asetpinjam.Minggu09ExceptionTest
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.046 s -- in id.ac.upb.asetpinjam.Minggu09ExceptionTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] 
[INFO] ----------------------< id.ac.upb:asetpinjam-api >----------------------
[INFO] Building Aset-Pinjam API (minggu 12-15) 0.1.0                      [3/3]
[INFO]   from api\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ asetpinjam-api ---
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO] Copying 0 resource from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.14.1:compile (default-compile) @ asetpinjam-api ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ asetpinjam-api ---
[INFO] skip non existing resourceDirectory D:\#Semester 3\Object Oriented Programming\oop-202601-250202917\api\src\test\resources
[INFO] 
[INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ asetpinjam-api ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- surefire:3.5.6:test (default-test) @ asetpinjam-api ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 0, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary for Aset-Pinjam (OOP 202601) 0.1.0:
[INFO] 
[INFO] Aset-Pinjam (OOP 202601) ........................... SUCCESS [  0.005 s]
[INFO] Aset-Pinjam Core (minggu 1-11) ..................... SUCCESS [  2.761 s]
[INFO] Aset-Pinjam API (minggu 12-15) ..................... SUCCESS [  1.137 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  4.535 s
[INFO] Finished at: 2026-12-08T22:25:19+07:00
[INFO] ------------------------------------------------------------------------
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> 
```