# 🏆 GUI-DATA-RANK — Papan Peringkat Peserta

Proyek Java Swing dengan tema **Ranking Nilai Peserta** yang menarik.
Dibuat sebagai referensi OOP menggunakan struktur mirip **LaundryGUI**.

---

## 🗂 Struktur OOP

| File               | Peran                                  | Analogi LaundryGUI        |
|--------------------|----------------------------------------|---------------------------|
| `DataPeserta.java` | Abstract Class + Inner Class           | `TransaksiLaundry.java`   |
| `Penilaian.java`   | Interface                              | `Pembayaran.java`         |
| `RankingGUI.java`  | Main Class (extends + implements)      | `LaundryGUI.java`         |

### Konsep OOP yang digunakan:
- ✅ **Abstract Class** (`DataPeserta`) — abstract method `getNilai()`
- ✅ **Inner Class** (`EntryRanking` di dalam `DataPeserta`)
- ✅ **Interface** (`Penilaian`) — method `getPredikat()` & `getMedal()`
- ✅ **Inheritance** — `RankingGUI extends DataPeserta`
- ✅ **Polymorphism** — `RankingGUI implements Penilaian`
- ✅ **Encapsulation** — field `protected` di abstract class

---

## 🎨 Fitur GUI

- **Dark Luxury Theme** — Warna navy gelap dengan aksen emas
- **Auto Ranking** — Data otomatis diurutkan dari nilai tertinggi
- **Medal 🥇🥈🥉** — Warna khusus untuk 3 besar (gold/silver/bronze)
- **Live Statistik** — Total peserta, nilai tertinggi, rata-rata
- **Status Bar** — Feedback aksi real-time di header
- **Shortcut** — [Enter] di field Nilai langsung tambah data

---

## ▶ Cara Compile & Jalankan

### Dari terminal (dalam folder yang berisi folder `RankingGUI/`):

```bash
# Compile semua file
javac RankingGUI/*.java

# Jalankan
java RankingGUI.RankingGUI
```

### Atau dari dalam folder RankingGUI/:

```bash
cd RankingGUI
javac *.java
cd ..
java RankingGUI.RankingGUI
```

---

## 📋 Cara Pakai Aplikasi

1. **Isi form** di sidebar kiri: Nama, Kategori/Mapel, Nilai (0–100)
2. Klik **TAMBAH DATA** atau tekan **[Enter]** di field Nilai
3. Data otomatis masuk ke tabel dan diurutkan berdasarkan nilai
4. Klik baris di tabel → klik **HAPUS PILIHAN** untuk hapus satu data
5. Klik **RESET SEMUA** untuk hapus semua data

---

## 🏷 Predikat Nilai

| Range   | Predikat          |
|---------|-------------------|
| 90–100  | A ★ Sangat Baik   |
| 80–89   | B ◆ Baik          |
| 70–79   | C ● Cukup         |
| 60–69   | D ▲ Kurang        |
| 0–59    | E ✖ Sangat Kurang |

---

*Muhammad Farhan Fauzi Akbar - I.2510513*
