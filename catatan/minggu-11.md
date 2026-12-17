# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Saya melengkapi `JdbcAsetDAO` untuk menyimpan, mencari, membaca semua, memperbarui, dan menghapus aset menggunakan JDBC. Saya juga melengkapi `JdbcPeminjamanDAO` untuk menyimpan peminjaman, mencari berdasarkan ID, dan memperbarui status. Pembuatan aset hasil pembacaan database menggunakan `AsetFactory`, sedangkan aset pada peminjaman dibaca melalui `AsetDAO`.

## Keputusan desain
Hierarki aset dipetakan ke satu tabel `aset` dengan kolom khusus jenis aset, sebagaimana skema yang sudah disediakan. Nilai status dan kondisi aset tetap disimpan dan dipulihkan saat membaca. Untuk membaca peminjaman, nama peminjam diambil melalui JOIN ke tabel `peminjam`; asetnya dimuat melalui DAO yang disuntikkan.

## Kendala
Tes DAO membutuhkan PostgreSQL aktif dan variabel lingkungan `DB_URL`, `DB_USER`, serta `DB_PASSWORD`. Pada lingkungan ini `DB_URL` tidak diatur dan perintah Docker tidak tersedia, sehingga tes integrasi minggu ini dilewati.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: implementasi `JdbcAsetDAO` dan `JdbcPeminjamanDAO`, serta penyusunan catatan
- Prompt utama: "Bantu saya mengerjakan tugas minggu ke-11, terutama bagian DAO JDBC, dengan menyesuaikan kode yang sudah ada."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya tetap mengikuti struktur kode dan database yang sudah tersedia supaya tidak mengganggu bagian program yang telah dikerjakan sebelumnya.
- Satu hal yang saya pahami lebih baik sekarang: `PreparedStatement` memisahkan nilai masukan dari SQL, sementara DAO menjaga akses JDBC terpisah dari logika model.

## Hasil Pengujian

```
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> mvn -B -ntp test "-Dgroups=week11"
[INFO] Scanning for projects...
[INFO] Loaded 24928 auto-discovered prefixes for remote repository central (prefixes-central.txt)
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
[INFO] Running id.ac.upb.asetpinjam.Minggu11DaoTest
[WARNING] Tests run: 10, Failures: 0, Errors: 0, Skipped: 10, Time elapsed: 0.018 s -- in id.ac.upb.asetpinjam.Minggu11DaoTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 10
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
[INFO] Recompiling the module because of added or removed source files.
[INFO] Compiling 12 source files with javac [debug parameters release 21] to target\classes
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ asetpinjam-api ---
[INFO] skip non existing resourceDirectory D:\#Semester 3\Object Oriented Programming\oop-202601-250202917\api\src\test\resources
[INFO] 
[INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ asetpinjam-api ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 2 source files with javac [debug parameters release 21] to target\test-classes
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
[INFO] Aset-Pinjam (OOP 202601) ........................... SUCCESS [  0.004 s]
[INFO] Aset-Pinjam Core (minggu 1-11) ..................... SUCCESS [  3.569 s]
[INFO] Aset-Pinjam API (minggu 12-15) ..................... SUCCESS [  9.268 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  13.616 s
[INFO] Finished at: 2026-12-17T20:32:48+07:00
[INFO] ------------------------------------------------------------------------
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> 
```