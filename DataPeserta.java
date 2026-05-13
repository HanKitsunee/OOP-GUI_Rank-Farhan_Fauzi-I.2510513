package RankingGUI;

/**
 * Abstract class DataPeserta
 * Referensi: TransaksiLaundry.java dari LaundryGUI
 *
 * Menyimpan data dasar peserta dan mendefinisikan
 * abstract method getNilai() yang wajib di-override.
 * Memiliki Inner Class: EntryRanking untuk menyimpan
 * detail satu entri data peserta.
 */
public abstract class DataPeserta {

    protected String namaPeserta;
    protected String kategori;

    DataPeserta(String namaPeserta, String kategori) {
        this.namaPeserta = namaPeserta;
        this.kategori    = kategori;
    }

    // ── ABSTRACT METHOD (wajib diimplementasikan) ─────────────────
    abstract int getNilai();

    // ── INNER CLASS (seperti DetailLaundry di referensi) ──────────
    class EntryRanking {

        String nama;
        String kategori;
        int    nilai;

        EntryRanking(String nama, String kategori, int nilai) {
            this.nama     = nama;
            this.kategori = kategori;
            this.nilai    = nilai;
        }

        String tampilDetail() {
            return "Nama     : " + nama
                 + "\nKategori : " + kategori
                 + "\nNilai    : " + nilai;
        }
    }
}
