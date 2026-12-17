# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Saya melengkapi `AsetController` dan `AsetService` untuk menyediakan endpoint pembuatan, pencarian, daftar, dan penghapusan aset melalui REST API. Pembuatan objek aset dipusatkan pada `AsetFactory`, sedangkan penyimpanan tetap menggunakan `InMemoryAsetRepository` yang disediakan.

## Keputusan desain
Saya memetakan atribut `AsetRequest` berdasarkan jenis aset. Untuk `RUANG`, kapasitas dikonversi menjadi `String` atau dikirim sebagai `null`; untuk `LAPTOP`, spesifikasi dan nomor inventaris diteruskan; untuk `ALAT_LAB`, laboratorium dan tingkat risiko diteruskan ke factory. Implementasi kode ganda disiapkan pada lapisan service dan dipetakan menjadi HTTP 409 agar konsisten dengan aturan API minggu berikutnya.

## Kendala
Tidak ada kendala kode utama. Validasi atribut khusus jenis dilakukan melalui `AsetFactory` dengan `IllegalArgumentException`, yang dipetakan oleh `GlobalExceptionHandler` menjadi respons HTTP 400.

## Penggunaan AI
- Alat yang dipakai: Copilot SDK in VS Code
- Bagian yang dibantu AI: Membantu pengerjaan AsetController, AsetService, pemetaan exception, dan penyusunan catatan.
- Prompt utama: "Saya sedang mengerjakan REST API menggunakan Spring Boot. Saya masih perlu bantuan pada bagian controller, service, dan penanganan exception untuk tugas minggu 12."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memeriksa kembali hasil kode dan hanya menggunakan bagian yang diperlukan untuk tugas minggu 12. Penyimpanan aset tetap menggunakan repository in-memory yang sudah disediakan karena belum perlu diubah.
- Satu hal yang saya pahami lebih baik sekarang: Saya jadi lebih memahami cara kerja REST API, terutama hubungan antara controller, service, factory, dan repository dalam proses pengelolaan data aset.

## Hasil Pengujian

```
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> mvn -B -ntp test "-Dgroups=week12"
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
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 0, Failures: 0, Errors: 0, Skipped: 0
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
[INFO] Running id.ac.upb.asetpinjam.api.Minggu12AsetApiTest
21:29:44.386 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [id.ac.upb.asetpinjam.api.Minggu12AsetApiTest]: Minggu12AsetApiTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
21:29:44.564 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration id.ac.upb.asetpinjam.api.AsetPinjamApplication for test class id.ac.upb.asetpinjam.api.Minggu12AsetApiTest

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::               (v3.5.16)

2026-12-17T21:29:45.306+07:00  INFO 10464 --- [asetpinjam-api] [           main] i.a.u.a.api.Minggu12AsetApiTest          : Starting Minggu12AsetApiTest using Java 21.0.12.1 with PID 10464 (started by ThinkPad_X13 Yoga in D:\#Semester 3\Object Oriented Programming\oop-202601-250202917\api)
2026-12-17T21:29:45.308+07:00  INFO 10464 --- [asetpinjam-api] [           main] i.a.u.a.api.Minggu12AsetApiTest          : No active profile set, falling back to 1 default profile: "default"
2026-12-17T21:29:47.754+07:00  INFO 10464 --- [asetpinjam-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-12-17T21:29:47.755+07:00  INFO 10464 --- [asetpinjam-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-12-17T21:29:47.758+07:00  INFO 10464 --- [asetpinjam-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 1 ms
2026-12-17T21:29:47.835+07:00  INFO 10464 --- [asetpinjam-api] [           main] i.a.u.a.api.Minggu12AsetApiTest          : Started Minggu12AsetApiTest in 2.939 seconds (process running for 4.328)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
OpenJDK 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\ThinkPad_X13 Yoga\.m2\repository\net\bytebuddy\byte-buddy-agent\1.17.8\byte-buddy-agent-1.17.8.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.290 s -- in id.ac.upb.asetpinjam.api.Minggu12AsetApiTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary for Aset-Pinjam (OOP 202601) 0.1.0:
[INFO] 
[INFO] Aset-Pinjam (OOP 202601) ........................... SUCCESS [  0.005 s]
[INFO] Aset-Pinjam Core (minggu 1-11) ..................... SUCCESS [  3.768 s]
[INFO] Aset-Pinjam API (minggu 12-15) ..................... SUCCESS [  7.056 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  11.587 s
[INFO] Finished at: 2026-12-17T21:29:49+07:00
[INFO] ------------------------------------------------------------------------
PS D:\#Semester 3\Object Oriented Programming\oop-202601-250202917> 
```
