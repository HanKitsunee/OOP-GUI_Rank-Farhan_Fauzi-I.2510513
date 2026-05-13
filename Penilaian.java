package RankingGUI;

/**
 * Interface Penilaian
 * Referensi: Pembayaran.java dari LaundryGUI
 *
 * Mendefinisikan kontrak untuk sistem penilaian:
 * - getPredikat() : ubah nilai numerik jadi huruf + keterangan
 * - getMedal()    : tampilkan medal/badge untuk peringkat teratas
 */
public interface Penilaian {

    String getPredikat(int nilai);

    String getMedal(int rank);
}
