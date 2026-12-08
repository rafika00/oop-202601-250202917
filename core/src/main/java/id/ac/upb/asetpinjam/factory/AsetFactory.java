package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null.");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("Atribut aset tidak boleh null.");
        }

        switch (jenis) {
            case RUANG:
                wajibJumlahAtribut(atribut, 1);
                if (atribut[0] == null) {
                    throw new IllegalArgumentException("Kapasitas ruang tidak boleh null.");
                }
                return new Ruang(kode, nama, Integer.parseInt(atribut[0].trim()));
            case LAPTOP:
                wajibJumlahAtribut(atribut, 2);
                return new Laptop(kode, nama, atribut[0], atribut[1]);
            case ALAT_LAB:
                wajibJumlahAtribut(atribut, 2);
                if (atribut[1] == null) {
                    throw new IllegalArgumentException("Tingkat risiko tidak boleh null.");
                }
                return new AlatLab(kode, nama, atribut[0], TingkatRisiko.valueOf(atribut[1]));
            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal: " + jenis);
        }
    }

    private static void wajibJumlahAtribut(String[] atribut, int jumlah) {
        if (atribut.length != jumlah) {
            throw new IllegalArgumentException("Jumlah atribut tidak sesuai untuk jenis aset.");
        }
    }
}
