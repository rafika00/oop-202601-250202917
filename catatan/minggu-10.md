# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya melengkapi `AsetFactory.buat()` untuk membuat ruang, laptop, dan alat laboratorium sesuai jenis serta menolak jenis, jumlah atribut, dan nilai yang tidak sah. Saya juga melengkapi `LayananDenda` agar strategi denda disuntikkan lewat konstruktor dan digunakan saat menghitung denda. Saya menambahkan tes mandiri untuk jalur pembuatan aset, input tidak valid, serta delegasi strategi.

## Keputusan desain
Factory memakai satu cabang untuk tiap `JenisAset`, memvalidasi jumlah atribut sebelum membuat objek, dan menyerahkan validasi atribut khusus kepada konstruktor model. Strategi disimpan sebagai field `final`; `hitung()` meneruskan aset dan jumlah hari kepada strategi yang diberikan. Tes input salah penting untuk memastikan factory menjaga kontraknya, sedangkan tes delegasi membuktikan strategi dapat diganti tanpa mengubah layanan.

Keputusan bentrok batas waktu tetap menggunakan rentang setengah terbuka: peminjaman yang selesai tepat saat peminjaman lain dimulai tidak bentrok. Keputusan dan tesnya dicatat pada A-01 di `docs/asumsi.md`. Tes prioritas lainnya adalah pemetaan tiap variasi aset, angka kapasitas yang tidak sah, dan strategi null karena semuanya merupakan ketentuan eksplisit minggu ini.

## Kendala
Tes awal memakai keluaran kelas lama sehingga implementasi terbaru belum tervalidasi. Saya menjalankan ulang dari build bersih; hasil tersebut memastikan kode utama dan tes dikompilasi ulang.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: `AsetFactory.buat()`, `LayananDenda`
- Prompt utama: "Bantu memahami dan menyesuaikan implementasi dengan ketentuan minggu ini serta tugas sebelumnya yang berkaitan. Tetap perhatikan batasan yang sudah ditentukan."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Implementasi dibatasi pada dua kelas yang ditentukan
- Satu hal yang saya pahami lebih baik sekarang: Strategy dapat diganti dengan menyuntikkan implementasi aturan ke layanan, sementara Factory memusatkan validasi dan pembuatan subclass berdasarkan jenis aset.

## Hasil Pengujian

```
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> mvn -B -ntp test "-Dgroups=week10"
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
[INFO] Recompiling the module because of added or removed source files.
[INFO] Compiling 14 source files with javac [debug parameters release 21] to target\test-classes
[INFO] 
[INFO] --- surefire:3.5.6:test (default-test) @ asetpinjam-core ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running id.ac.upb.asetpinjam.mahasiswa.PatternMahasiswaTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.107 s -- in id.ac.upb.asetpinjam.mahasiswa.PatternMahasiswaTest
[INFO] Running id.ac.upb.asetpinjam.Minggu10PatternTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.032 s -- in id.ac.upb.asetpinjam.Minggu10PatternTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 17, Failures: 0, Errors: 0, Skipped: 0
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
[INFO] Aset-Pinjam (OOP 202601) ........................... SUCCESS [  0.004 s]
[INFO] Aset-Pinjam Core (minggu 1-11) ..................... SUCCESS [  4.503 s]
[INFO] Aset-Pinjam API (minggu 12-15) ..................... SUCCESS [  1.149 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  6.278 s
[INFO] Finished at: 2026-12-08T23:11:28+07:00
[INFO] ------------------------------------------------------------------------
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> 
```