package RankingGUI;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

/**
 * RankingGUI — Main Class
 * Referensi: LaundryGUI.java dari LaundryGUI
 *
 * extends   DataPeserta   (Abstract Class)
 * implements Penilaian    (Interface)
 *
 * Fitur:
 *  - Input data peserta (nama, kategori, nilai)
 *  - Auto-ranking berdasarkan nilai tertinggi
 *  - Medal 🥇🥈🥉 untuk 3 besar
 *  - Statistik live (total, tertinggi, rata-rata)
 *  - Hapus data per baris atau reset semua
 *  - Dark luxury UI dengan warna dinamis per peringkat
 */
public class RankingGUI extends DataPeserta implements Penilaian {

    // ══════════════════════════════════════════════════════════════
    //  PALETTE — Dark Luxury Esports Theme
    // ══════════════════════════════════════════════════════════════
    static final Color BG_APP     = new Color(11, 16, 28);
    static final Color BG_SIDEBAR = new Color(16, 24, 42);
    static final Color BG_CARD    = new Color(22, 33, 58);
    static final Color BG_INPUT   = new Color(28, 42, 72);
    static final Color BG_TABLE   = new Color(14, 20, 36);

    static final Color GOLD       = new Color(220, 175, 50);
    static final Color GOLD_DIM   = new Color(100, 80, 20);
    static final Color SILVER     = new Color(190, 195, 210);
    static final Color SILVER_DIM = new Color(55, 60, 75);
    static final Color BRONZE     = new Color(180, 105, 45);
    static final Color BRONZE_DIM = new Color(55, 32, 12);

    static final Color ACCENT     = new Color(80, 140, 255);
    static final Color ACCENT2    = new Color(130, 80, 255);
    static final Color BTN_ADD    = new Color(34, 120, 210);
    static final Color BTN_DEL    = new Color(200, 50, 60);
    static final Color BTN_RST    = new Color(60, 68, 95);
    static final Color BTN_EXP    = new Color(30, 130, 90);

    static final Color TEXT_HI    = new Color(230, 235, 255);
    static final Color TEXT_MID   = new Color(150, 160, 190);
    static final Color TEXT_LO    = new Color(80,  90, 120);

    static final Color ROW_ODD    = new Color(16, 23, 40);
    static final Color ROW_EVEN   = new Color(20, 30, 52);
    static final Color ROW_SEL    = new Color(40, 80, 160);
    static final Color BORDER     = new Color(35, 50, 90);

    // ══════════════════════════════════════════════════════════════
    //  COMPONENTS
    // ══════════════════════════════════════════════════════════════
    JFrame             frame;
    JTextField         txtNama, txtKategori, txtNilai;
    JTable             table;
    DefaultTableModel  model;
    JLabel             lblTotal, lblTertinggi, lblRataRata, lblStatus;

    // ══════════════════════════════════════════════════════════════
    //  DATA (list entri)
    // ══════════════════════════════════════════════════════════════
    List<EntryRanking> daftarPeserta = new ArrayList<>();

    // ──────────────────────────────────────────────────────────────
    RankingGUI() {
        super("", "");
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        buatGUI();
    }

    // ══════════════════════════════════════════════════════════════
    //  IMPLEMENT ABSTRACT METHOD  (getNilai dari DataPeserta)
    // ══════════════════════════════════════════════════════════════
    @Override
    int getNilai() {
        try { return Integer.parseInt(txtNilai.getText().trim()); }
        catch (NumberFormatException e) { return 0; }
    }

    // ══════════════════════════════════════════════════════════════
    //  IMPLEMENT INTERFACE  (Penilaian)
    // ══════════════════════════════════════════════════════════════
    @Override
    public String getPredikat(int nilai) {
        if (nilai >= 90) return "A  ★ Sangat Baik";
        if (nilai >= 80) return "B  ◆ Baik";
        if (nilai >= 70) return "C  ● Cukup";
        if (nilai >= 60) return "D  ▲ Kurang";
        return                  "E  ✖ Sangat Kurang";
    }

    @Override
    public String getMedal(int rank) {
        if (rank == 1) return "  \uD83E\uDD47  1st";
        if (rank == 2) return "  \uD83E\uDD48  2nd";
        if (rank == 3) return "  \uD83E\uDD49  3rd";
        return String.format("      #%d", rank);
    }

    // ══════════════════════════════════════════════════════════════
    //  BUILD GUI
    // ══════════════════════════════════════════════════════════════
    void buatGUI() {
        frame = new JFrame("  \uD83C\uDFC6  GUI-DATA-RANK  —  Papan Peringkat Peserta");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(980, 680);
        frame.setMinimumSize(new Dimension(860, 560));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG_APP);
        frame.setLayout(new BorderLayout(0, 0));

        frame.add(buatHeader(),   BorderLayout.NORTH);
        frame.add(buatSidebar(),  BorderLayout.WEST);
        frame.add(buatMainArea(), BorderLayout.CENTER);
        frame.add(buatFooter(),   BorderLayout.SOUTH);

        frame.setVisible(true);

        // Focus ke field pertama
        SwingUtilities.invokeLater(() -> txtNama.requestFocus());
    }

    // ── HEADER ────────────────────────────────────────────────────
    JPanel buatHeader() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Gradient background
                GradientPaint gp = new GradientPaint(
                    0, 0,           new Color(8, 15, 40),
                    getWidth(), 0,  new Color(30, 10, 60));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Gold bottom line
                g2.setColor(GOLD);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
                // Decorative dots
                g2.setColor(new Color(GOLD.getRed(), GOLD.getGreen(), GOLD.getBlue(), 40));
                for (int x = 20; x < getWidth(); x += 30) {
                    g2.fillOval(x, getHeight() / 2 - 1, 2, 2);
                }
            }
        };
        header.setOpaque(false);
        header.setPreferredSize(new Dimension(0, 72));
        header.setLayout(new BorderLayout(20, 0));
        header.setBorder(new EmptyBorder(0, 24, 0, 24));

        // Left: icon + title
        JPanel leftPart = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPart.setOpaque(false);

        JLabel iconLbl = new JLabel("\uD83C\uDFC6");
        iconLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));

        JPanel titleStack = new JPanel();
        titleStack.setOpaque(false);
        titleStack.setLayout(new BoxLayout(titleStack, BoxLayout.Y_AXIS));

        JLabel titleMain = new JLabel("PAPAN PERINGKAT PESERTA");
        titleMain.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleMain.setForeground(GOLD);

        JLabel titleSub = new JLabel("GUI-DATA-RANK  •  Sistem Ranking Otomatis");
        titleSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        titleSub.setForeground(TEXT_MID);

        titleStack.add(titleMain);
        titleStack.add(Box.createVerticalStrut(2));
        titleStack.add(titleSub);

        leftPart.add(iconLbl);
        leftPart.add(titleStack);

        // Right: live status
        lblStatus = new JLabel("● SIAP");
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblStatus.setForeground(new Color(80, 220, 120));

        header.add(leftPart,  BorderLayout.WEST);
        header.add(lblStatus, BorderLayout.EAST);
        return header;
    }

    // ── SIDEBAR (input + statistik) ───────────────────────────────
    JPanel buatSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(BG_SIDEBAR);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        sidebar.setPreferredSize(new Dimension(280, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER),
            new EmptyBorder(16, 14, 16, 14)
        ));

        // ── Judul seksi input ──
        sidebar.add(buatSeksiLabel("\u270F  INPUT DATA PESERTA"));
        sidebar.add(Box.createVerticalStrut(12));

        txtNama     = buatTextField();
        txtKategori = buatTextField();
        txtNilai    = buatTextField();

        sidebar.add(buatGrupField("\uD83D\uDC64  Nama Peserta",  txtNama));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(buatGrupField("\uD83D\uDCDA  Kategori / Mapel", txtKategori));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(buatGrupField("\uD83C\uDFAF  Nilai  (0 – 100)",  txtNilai));
        sidebar.add(Box.createVerticalStrut(18));

        // Enter shortcut di txtNilai langsung tambah
        txtNilai.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) tambahData();
            }
        });

        // ── Tombol aksi ──
        JButton btnTambah = buatTombol("\u2795  TAMBAH DATA",   BTN_ADD);
        JButton btnHapus  = buatTombol("\uD83D\uDDD1  HAPUS PILIHAN", BTN_DEL);
        JButton btnReset  = buatTombol("\uD83D\uDD04  RESET SEMUA",  BTN_RST);

        btnTambah.addActionListener(e -> tambahData());
        btnHapus .addActionListener(e -> hapusData());
        btnReset .addActionListener(e -> resetData());

        sidebar.add(btnTambah);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnHapus);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnReset);

        // ── Divider ──
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(buatDivider());
        sidebar.add(Box.createVerticalStrut(14));

        // ── Statistik ──
        sidebar.add(buatSeksiLabel("\uD83D\uDCCA  STATISTIK LIVE"));
        sidebar.add(Box.createVerticalStrut(12));

        lblTotal     = buatStatLabel();
        lblTertinggi = buatStatLabel();
        lblRataRata  = buatStatLabel();

        sidebar.add(buatStatCard("\uD83D\uDC65  Total Peserta",    lblTotal));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(buatStatCard("\uD83D\uDD1D  Nilai Tertinggi",  lblTertinggi));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(buatStatCard("\uD83D\uDCC8  Rata-rata Nilai",  lblRataRata));

        updateStats();

        sidebar.add(Box.createVerticalGlue());
        return sidebar;
    }

    // ── MAIN AREA (tabel ranking) ─────────────────────────────────
    JPanel buatMainArea() {
        JPanel area = new JPanel(new BorderLayout(0, 10));
        area.setBackground(BG_APP);
        area.setBorder(new EmptyBorder(16, 16, 0, 16));

        // Sub-header tabel
        JPanel subHdr = new JPanel(new BorderLayout());
        subHdr.setOpaque(false);

        JLabel lblJudul = new JLabel("\uD83D\uDCC4  Daftar Peringkat");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setForeground(TEXT_HI);

        JLabel lblHint = new JLabel("Klik baris untuk memilih  •  [Enter] di field Nilai = Tambah");
        lblHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblHint.setForeground(TEXT_LO);

        subHdr.add(lblJudul, BorderLayout.WEST);
        subHdr.add(lblHint,  BorderLayout.EAST);
        area.add(subHdr, BorderLayout.NORTH);

        // Table setup
        String[] cols = { "Peringkat", "Nama Peserta", "Kategori", "Nilai", "Predikat" };
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
            @Override public Class<?> getColumnClass(int c) {
                return (c == 3) ? Integer.class : String.class;
            }
        };

        table = new JTable(model);
        setupTabel();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(BG_TABLE);
        scroll.getViewport().setBackground(BG_TABLE);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER, 1));
        scroll.getVerticalScrollBar().setBackground(BG_TABLE);

        // Scrollbar styling
        scroll.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override protected void configureScrollBarColors() {
                this.thumbColor      = new Color(50, 70, 120);
                this.trackColor      = BG_TABLE;
                this.thumbHighlightColor = new Color(70, 100, 170);
            }
        });

        area.add(scroll, BorderLayout.CENTER);

        // Empty-state label (ditampilkan sebelum ada data)
        return area;
    }

    // ── FOOTER ────────────────────────────────────────────────────
    JPanel buatFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
        footer.setBackground(new Color(8, 12, 24));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER));

        JLabel lbl = new JLabel(
            "GUI-DATA-RANK  \u2022  OOP Java Project  \u2022  extends DataPeserta  implements Penilaian  \u2022  \u00A9 2025");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(TEXT_LO);
        footer.add(lbl);
        return footer;
    }

    // ══════════════════════════════════════════════════════════════
    //  TABEL SETUP + RENDERER
    // ══════════════════════════════════════════════════════════════
    void setupTabel() {
        table.setRowHeight(42);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_HI);
        table.setBackground(ROW_ODD);
        table.setGridColor(new Color(28, 40, 68));
        table.setSelectionBackground(ROW_SEL);
        table.setSelectionForeground(Color.WHITE);
        table.setShowVerticalLines(true);
        table.setIntercellSpacing(new Dimension(1, 1));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(false);

        // Header
        JTableHeader th = table.getTableHeader();
        th.setBackground(new Color(10, 18, 45));
        th.setForeground(GOLD);
        th.setFont(new Font("Segoe UI", Font.BOLD, 13));
        th.setPreferredSize(new Dimension(0, 44));
        th.setReorderingAllowed(false);
        th.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, GOLD_DIM));

        // Column widths
        int[] w = { 110, 200, 150, 80, 200 };
        for (int i = 0; i < w.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(w[i]);

        // Nilai column: right-align
        DefaultTableCellRenderer centerR = new DefaultTableCellRenderer();
        centerR.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(3).setCellRenderer(centerR);

        // Custom color renderer
        table.setDefaultRenderer(Object.class,   new RankRenderer());
        table.setDefaultRenderer(Integer.class,  new RankRenderer());
    }

    // ── Custom Cell Renderer (inner class, mirip DetailLaundry) ───
    class RankRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(
                JTable t, Object val, boolean sel, boolean foc, int row, int col) {
            super.getTableCellRendererComponent(t, val, sel, foc, row, col);

            setBorder(new EmptyBorder(0, 10, 0, 10));
            setHorizontalAlignment(col == 3 ? JLabel.CENTER : JLabel.LEFT);

            if (sel) {
                setBackground(ROW_SEL);
                setForeground(Color.WHITE);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                return this;
            }

            // Warna khusus per peringkat
            if (row == 0) {
                setBackground(new Color(42, 32, 5));
                setForeground(GOLD);
                setFont(new Font("Segoe UI", col == 0 ? Font.BOLD : Font.PLAIN, 13));
            } else if (row == 1) {
                setBackground(new Color(30, 30, 42));
                setForeground(SILVER);
                setFont(new Font("Segoe UI", col == 0 ? Font.BOLD : Font.PLAIN, 13));
            } else if (row == 2) {
                setBackground(new Color(38, 22, 10));
                setForeground(BRONZE);
                setFont(new Font("Segoe UI", col == 0 ? Font.BOLD : Font.PLAIN, 13));
            } else {
                setBackground(row % 2 == 0 ? ROW_ODD : ROW_EVEN);
                setForeground(TEXT_HI);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
            }
            return this;
        }
    }

    // ══════════════════════════════════════════════════════════════
    //  OPERASI DATA
    // ══════════════════════════════════════════════════════════════
    void tambahData() {
        String nama   = txtNama.getText().trim();
        String kat    = txtKategori.getText().trim();
        String nilStr = txtNilai.getText().trim();

        if (nama.isEmpty() || kat.isEmpty() || nilStr.isEmpty()) {
            setStatus("\u26A0  Semua field harus diisi!", new Color(240, 180, 40));
            return;
        }

        int nilai;
        try {
            nilai = Integer.parseInt(nilStr);
            if (nilai < 0 || nilai > 100) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            setStatus("\u274C  Nilai harus angka 0 – 100!", BTN_DEL);
            return;
        }

        // Gunakan field abstract class + inner class
        namaPeserta = nama;
        kategori    = kat;
        EntryRanking entry = new EntryRanking(nama, kat, nilai);
        daftarPeserta.add(entry);

        updateTabel();
        clearInput();
        setStatus("\u2705  Data \"" + nama + "\" berhasil ditambahkan!", new Color(60, 200, 100));
        txtNama.requestFocus();
    }

    void hapusData() {
        int row = table.getSelectedRow();
        if (row < 0) {
            setStatus("\u2139  Pilih baris yang ingin dihapus.", TEXT_MID);
            return;
        }
        String nama  = (String)  model.getValueAt(row, 1);
        int    nilai = (Integer) model.getValueAt(row, 3);

        daftarPeserta.removeIf(e -> e.nama.equals(nama) && e.nilai == nilai);
        updateTabel();
        setStatus("\uD83D\uDDD1  Data \"" + nama + "\" dihapus.", BTN_DEL);
    }

    void resetData() {
        if (daftarPeserta.isEmpty()) {
            setStatus("\u2139  Tidak ada data untuk direset.", TEXT_MID);
            return;
        }
        int opt = JOptionPane.showConfirmDialog(frame,
            "Reset semua data ranking?\nTindakan ini tidak dapat dibatalkan.",
            "Konfirmasi Reset", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (opt == JOptionPane.YES_OPTION) {
            daftarPeserta.clear();
            updateTabel();
            setStatus("\uD83D\uDD04  Semua data telah direset.", TEXT_MID);
        }
    }

    void updateTabel() {
        // Sort descending by nilai
        daftarPeserta.sort((a, b) -> Integer.compare(b.nilai, a.nilai));
        model.setRowCount(0);
        for (int i = 0; i < daftarPeserta.size(); i++) {
            EntryRanking e = daftarPeserta.get(i);
            model.addRow(new Object[] {
                getMedal(i + 1),
                e.nama,
                e.kategori,
                e.nilai,
                getPredikat(e.nilai)
            });
        }
        updateStats();
    }

    void updateStats() {
        int n = daftarPeserta.size();
        lblTotal.setText(String.valueOf(n));

        if (n == 0) {
            lblTertinggi.setText("—");
            lblRataRata .setText("—");
        } else {
            int    max = daftarPeserta.stream().mapToInt(e -> e.nilai).max().orElse(0);
            double avg = daftarPeserta.stream().mapToInt(e -> e.nilai).average().orElse(0);
            lblTertinggi.setText(String.valueOf(max));
            lblRataRata .setText(String.format("%.1f", avg));
        }
    }

    void clearInput() {
        txtNama.setText("");
        txtKategori.setText("");
        txtNilai.setText("");
    }

    void setStatus(String msg, Color color) {
        lblStatus.setText(msg);
        lblStatus.setForeground(color);
        // Auto-reset ke idle setelah 3 detik
        javax.swing.Timer t = new javax.swing.Timer(3000, ev -> {
            lblStatus.setText("● SIAP");
            lblStatus.setForeground(new Color(80, 220, 120));
        });
        t.setRepeats(false);
        t.start();
    }

    // ══════════════════════════════════════════════════════════════
    //  UI HELPER METHODS
    // ══════════════════════════════════════════════════════════════
    JLabel buatSeksiLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(GOLD);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    JTextField buatTextField() {
        JTextField tf = new JTextField();
        tf.setBackground(BG_INPUT);
        tf.setForeground(TEXT_HI);
        tf.setCaretColor(GOLD);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(6, 10, 6, 10)));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return tf;
    }

    JPanel buatGrupField(String label, JTextField tf) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(TEXT_MID);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lbl);
        p.add(Box.createVerticalStrut(4));
        p.add(tf);
        return p;
    }

    JButton buatTombol(String text, Color bg) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = getModel().isRollover() ? bg.brighter() : bg;
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                // Highlight strip
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight() / 2, 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setPreferredSize(new Dimension(240, 36));
        return btn;
    }

    JLabel buatStatLabel() {
        JLabel lbl = new JLabel("—");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(ACCENT);
        lbl.setHorizontalAlignment(JLabel.RIGHT);
        return lbl;
    }

    JPanel buatStatCard(String labelText, JLabel valueLbl) {
        JPanel card = new JPanel(new BorderLayout(8, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.setColor(BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            }
        };
        card.setOpaque(false);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        card.setBorder(new EmptyBorder(6, 10, 6, 10));

        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(TEXT_MID);

        card.add(lbl,      BorderLayout.WEST);
        card.add(valueLbl, BorderLayout.EAST);
        return card;
    }

    JSeparator buatDivider() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER);
        sep.setBackground(BORDER);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        return sep;
    }

    // ══════════════════════════════════════════════════════════════
    //  ENTRY POINT
    // ══════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        SwingUtilities.invokeLater(RankingGUI::new);
    }
}
