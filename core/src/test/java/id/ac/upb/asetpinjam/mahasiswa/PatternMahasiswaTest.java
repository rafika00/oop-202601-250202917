package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

@Tag("week10")
class PatternMahasiswaTest {

    @Test
    void factoryMembuatRuangDenganKapasitasYangDiberikan() {
        Aset aset = AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "80");

        assertThat(aset).isInstanceOf(Ruang.class);
        assertThat(aset.getKode()).isEqualTo("R-1");
        assertThat(aset.getNama()).isEqualTo("Aula");
        assertThat(((Ruang) aset).getKapasitas()).isEqualTo(80);
    }

    @Test
    void factoryMenolakKapasitasRuangYangBukanAngka() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "besar"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakKapasitasRuangTidakPositif() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "-1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakJumlahAtributRuangYangSalah() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "20", "tambahan"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMemetakanSpesifikasiDanInventarisLaptop() {
        Aset aset = AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "i7/32GB", "INV-7");

        assertThat(aset).isInstanceOf(Laptop.class);
        assertThat(((Laptop) aset).getSpesifikasi()).isEqualTo("i7/32GB");
        assertThat(((Laptop) aset).getNomorInventaris()).isEqualTo("INV-7");
    }

    @Test
    void factoryMenolakJumlahAtributLaptopYangSalah() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "i7/32GB"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "i7/32GB", "INV-7", "lain"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMemetakanLaboratoriumDanRisikoAlatLab() {
        Aset aset = AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Mikroskop", "Lab Biologi", "TINGGI");

        assertThat(aset).isInstanceOf(AlatLab.class);
        assertThat(((AlatLab) aset).getLaboratorium()).isEqualTo("Lab Biologi");
        assertThat(((AlatLab) aset).getTingkatRisiko()).isEqualTo(TingkatRisiko.TINGGI);
    }

    @Test
    void factoryMenolakJenisDanTingkatRisikoTidakSah() {
        assertThatThrownBy(() -> AsetFactory.buat(null, "X", "Aset"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab", "SANGAT-TINGGI"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab", (String) null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMeneruskanAsetDanHariKeStrategi() {
        Aset aset = new Ruang("R-1", "Aula", 10);
        LayananDenda layanan = new LayananDenda((asetDiterima, hari) ->
                asetDiterima == aset && hari == 4 ? 123L : -1L);

        assertThat(layanan.hitung(aset, 4)).isEqualTo(123L);
    }

    @Test
    void layananDendaMenolakStrategiNull() {
        assertThatThrownBy(() -> new LayananDenda(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
