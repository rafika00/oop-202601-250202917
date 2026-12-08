package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static id.ac.upb.asetpinjam.TestSupport.laptop;
import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

@Tag("week9")
class StatusdanKuotaTest {

    @Test
    void pengajuanTidakDihitungDalamKuota() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(pinjam("diajukan", peminjam("P1"), laptop("L-1"), 8, 9));

        assertThatCode(() -> jadwal.ajukan(pinjam("baru", peminjam("P1"), laptop("L-2"), 8, 9)))
                .doesNotThrowAnyException();
        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void statusDitolakDanDibatalkanTidakMenahanJadwal() {
        for (StatusPeminjaman status : new StatusPeminjaman[]{
                StatusPeminjaman.DITOLAK, StatusPeminjaman.DIBATALKAN}) {
            JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
            Peminjaman lama = pinjam("lama", peminjam("P1"), ruang("R-1"), 8, 10);
            lama.setStatusDariPenyimpanan(status);
            jadwal.tambah(lama);

            assertThat(jadwal.bentrok(pinjam("baru", peminjam("P2"), ruang("R-1"), 9, 11)))
                    .isFalse();
            assertThatCode(() -> jadwal.ajukan(pinjam("baru", peminjam("P2"), ruang("R-1"), 9, 11)))
                    .doesNotThrowAnyException();
            assertThat(jadwal.semuaUrutMulai()).hasSize(2);
        }
    }
}
