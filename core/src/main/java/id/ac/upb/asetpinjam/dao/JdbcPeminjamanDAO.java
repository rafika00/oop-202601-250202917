package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Minggu 11. Aturan sama dengan JdbcAsetDAO. Aset dimuat lewat AsetDAO yang diberikan,
 * peminjam dari tabel peminjam (join atau query terpisah, keputusan Anda).
 */
public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(Supplier<Connection> sumberKoneksi, AsetDAO asetDao) {
        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman peminjaman) {
        String sql = """
                INSERT INTO peminjaman
                    (id, peminjam_id, aset_kode, mulai, selesai, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, peminjaman.getId());
            pernyataan.setString(2, peminjaman.getPeminjam().id());
            pernyataan.setString(3, peminjaman.getAset().getKode());
            pernyataan.setTimestamp(4, Timestamp.valueOf(peminjaman.getMulai()));
            pernyataan.setTimestamp(5, Timestamp.valueOf(peminjaman.getSelesai()));
            pernyataan.setString(6, peminjaman.getStatus().name());
            pernyataan.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan peminjaman " + peminjaman.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = """
                SELECT p.id, p.peminjam_id, pm.nama AS peminjam_nama, p.aset_kode,
                       p.mulai, p.selesai, p.status
                FROM peminjaman p
                JOIN peminjam pm ON pm.id = p.peminjam_id
                WHERE p.id = ?
                """;

        String peminjamId;
        String peminjamNama;
        String asetKode;
        LocalDateTime mulai;
        LocalDateTime selesai;
        StatusPeminjaman status;
        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, id);
            try (ResultSet hasil = pernyataan.executeQuery()) {
                if (!hasil.next()) {
                    return Optional.empty();
                }
                peminjamId = hasil.getString("peminjam_id");
                peminjamNama = hasil.getString("peminjam_nama");
                asetKode = hasil.getString("aset_kode");
                mulai = hasil.getTimestamp("mulai").toLocalDateTime();
                selesai = hasil.getTimestamp("selesai").toLocalDateTime();
                status = StatusPeminjaman.valueOf(hasil.getString("status"));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari peminjaman " + id, e);
        }

        Aset aset = asetDao.cariByKode(asetKode)
                .orElseThrow(() -> new DataAksesException(
                        "Aset " + asetKode + " untuk peminjaman " + id + " tidak ditemukan",
                        new IllegalStateException("Data aset terkait tidak tersedia")));
        Peminjaman peminjaman = new Peminjaman(
                id, new Peminjam(peminjamId, peminjamNama), aset, mulai, selesai);
        peminjaman.setStatusDariPenyimpanan(status);
        return Optional.of(peminjaman);
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        if (status == null) {
            throw new IllegalArgumentException("Status peminjaman tidak boleh null.");
        }

        String sql = "UPDATE peminjaman SET status = ? WHERE id = ?";
        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, status.name());
            pernyataan.setString(2, id);
            return pernyataan.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui status peminjaman " + id, e);
        }
    }
}
