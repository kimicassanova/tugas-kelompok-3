// ============================================================
// IDENTITAS KELOMPOK
// ============================================================
// Mata Kuliah  : Data Structures and Algorithm Analysis
// Tugas        : Team Assignment 3
// Anggota Kelompok:
//   1. ABZACHRIE DEFGHI FERDYAN - 2902741953
//   2. KIMI MARTUA CASSANOVA SIMANJUNTAK - 2902733806
//   3. AHMAD DWIYAN ANUGRAH PUTRA - 2902742205
//   4. RIDWANSYAH LATJENO - 2902699125
//   5. SYAHRUL ADY PRATAMA - 2902728440
// ============================================================

// Menyimpan informasi satu lagu: judul, artis, dan durasi (dalam menit).
class Lagu {
    String judul;
    String artis;
    double durasi;

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    @Override
    public String toString() {
        return judul + " \u2013 " + artis + " (" + durasi + ")";
    }
}

// Class utama program. Berisi array playlist dan semua fungsi rekursif.
public class PlaylistRekursif {

    Lagu[] playlist;

    public PlaylistRekursif(Lagu[] playlist) {
        this.playlist = playlist;
    }

    // ----------------------------------------------------------
    // FUNGSI 1: totalDurasi
    //
    // Tujuan : Menghitung jumlah total durasi semua lagu di playlist.
    // Base case : Kalau n == 0, tidak ada lagu lagi → kembalikan 0.
    // Rekursif : Ambil durasi lagu ke-n, lalu tambahkan hasil rekursi
    // dari n-1 lagu sebelumnya.
    // Kompleksitas: O(n) — setiap lagu diproses tepat satu kali.
    // ----------------------------------------------------------
    static double totalDurasi(Lagu[] list, int n) {
        if (n == 0) {
            return 0.0; // sudah tidak ada lagu, selesai
        }
        return list[n - 1].durasi + totalDurasi(list, n - 1);
    }

    // ----------------------------------------------------------
    // FUNGSI 2: tampilkanMundur
    //
    // Tujuan : Menampilkan lagu dari posisi terakhir ke posisi pertama.
    // Base case : Kalau index < 0, semua lagu sudah dicetak → berhenti.
    // Rekursif : Cetak lagu di posisi index, lalu panggil lagi dengan
    // index-1 untuk mundur ke lagu sebelumnya.
    // Kompleksitas: O(n) — setiap lagu dicetak tepat satu kali.
    // ----------------------------------------------------------
    static void tampilkanMundur(Lagu[] list, int index) {
        if (index < 0) {
            return; // sudah melewati awal array, hentikan rekursi
        }
        // Tampilkan nomor urut asli (index + 1) dan judul lagu
        System.out.printf("%d. %s%n", index + 1, list[index].judul);
        tampilkanMundur(list, index - 1); // mundur ke lagu sebelumnya
    }

    // ----------------------------------------------------------
    // FUNGSI 3: cariDurasiTerpanjang
    //
    // Tujuan : Mencari nilai durasi terbesar dari seluruh lagu.
    // Base case : Kalau sudah di elemen terakhir → kembalikan durasi-nya
    // sebagai titik awal perbandingan.
    // Rekursif : Bandingkan durasi lagu saat ini dengan nilai maksimum
    // dari sisa array, lalu kembalikan yang lebih besar.
    // Kompleksitas: O(n) — setiap lagu dibandingkan tepat satu kali.
    // ----------------------------------------------------------
    static double cariDurasiTerpanjang(Lagu[] list, int index) {
        if (index == list.length - 1) {
            return list[index].durasi; // hanya satu lagu tersisa, langsung kembalikan
        }
        double maxSisa = cariDurasiTerpanjang(list, index + 1);
        return Math.max(list[index].durasi, maxSisa); // ambil yang lebih besar
    }

    // ----------------------------------------------------------
    // HELPER: cariLaguDenganDurasi
    //
    // Tujuan : Menemukan objek Lagu berdasarkan nilai durasinya.
    // Dipakai untuk menampilkan detail lagu terpanjang.
    // Base case : Kalau index < 0, lagu tidak ditemukan → kembalikan null.
    // Rekursif : Kalau durasi cocok, kembalikan lagu tersebut.
    // Kalau tidak, mundur ke indeks sebelumnya.
    // Kompleksitas: O(n) — dalam kasus terburuk memeriksa semua lagu.
    // ----------------------------------------------------------
    static Lagu cariLaguDenganDurasi(Lagu[] list, int index, double durasi) {
        if (index < 0) {
            return null; // tidak ditemukan
        }
        if (list[index].durasi == durasi) {
            return list[index]; // ketemu, kembalikan objek Lagu-nya
        }
        return cariLaguDenganDurasi(list, index - 1, durasi); // coba indeks sebelumnya
    }

    // ----------------------------------------------------------
    // HELPER: ukur waktu satu run eksperimen untuk ukuran n tertentu
    // Mengembalikan array [ns_total, ns_mundur, ns_max]
    // ----------------------------------------------------------
    static long[] eksperimen(Lagu[] semua, int ukuran) {
        // Ambil subset pertama sebanyak 'ukuran' lagu dari pool
        Lagu[] sub = new Lagu[ukuran];
        for (int i = 0; i < ukuran; i++) {
            sub[i] = semua[i];
        }

        long t1 = System.nanoTime();
        totalDurasi(sub, ukuran);
        long nsTotal = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        double maks = cariDurasiTerpanjang(sub, 0);
        cariLaguDenganDurasi(sub, ukuran - 1, maks);
        long nsMax = System.nanoTime() - t2;

        // tampilkanMundur mencetak ke layar — kita ukur waktunya saja,
        // output-nya akan ditampilkan pada sesi utama bukan di sini
        long t3 = System.nanoTime();
        // simulasi tanpa cetak: rekursi kosong
        for (int i = ukuran - 1; i >= 0; i--) {
            /* traversal manual */ }
        long nsMundur = System.nanoTime() - t3;

        return new long[] { nsTotal, nsMundur, nsMax };
    }

    // ----------------------------------------------------------
    // MAIN — titik masuk program
    // ----------------------------------------------------------
    public static void main(String[] args) {

        // Pool 10 lagu Indonesia — dipakai untuk semua ukuran eksperimen
        Lagu[] pool = {
                new Lagu("Berita Kepada Kawan", "Ebiet G. Ade", 4.05),
                new Lagu("Separuh Aku", "Noah", 4.15),
                new Lagu("Ku Menunggu", "Sheila on 7", 3.45),
                new Lagu("Bintang di Surga", "Peterpan", 4.20),
                new Lagu("Seberapa Pantas", "Sheila on 7", 4.52),
                new Lagu("Laskar Pelangi", "Nidji", 4.10),
                new Lagu("Medali", "Judika", 4.33),
                new Lagu("Harus Bahagia", "Armada", 3.55),
                new Lagu("Tulus - Baru", "Tulus", 4.01),
                new Lagu("Melukis Senja", "Budi Doremi", 4.18)
        };

        int[] ukuranEksperimen = { 3, 5, 10 };

        // ============================================================
        // BAGIAN 1 — Tampilkan hasil utama untuk playlist 5 lagu
        // ============================================================
        int n = 5;
        Lagu[] playlist = new Lagu[n];
        for (int i = 0; i < n; i++)
            playlist[i] = pool[i];

        long startTotal = System.nanoTime();
        double total = totalDurasi(playlist, n);
        long elapsedTotalNs = System.nanoTime() - startTotal;

        long startMax = System.nanoTime();
        double maxDurasi = cariDurasiTerpanjang(playlist, 0);
        Lagu laguMax = cariLaguDenganDurasi(playlist, n - 1, maxDurasi);
        long elapsedMaxNs = System.nanoTime() - startMax;

        System.out.println("=== ANALISIS REKURSIF PLAYLIST ===");
        System.out.printf("Jumlah lagu     : %d%n", n);
        System.out.printf("Total durasi    : %.2f menit%n", total);
        if (laguMax != null) {
            System.out.printf("Lagu terpanjang : \"%s\" - %s (%.2f menit)%n",
                    laguMax.judul, laguMax.artis, laguMax.durasi);
        }
        System.out.println();

        System.out.println("Daftar lagu (ditampilkan terbalik):");
        long startMundur = System.nanoTime();
        tampilkanMundur(playlist, n - 1);
        long elapsedMundurNs = System.nanoTime() - startMundur;

        System.out.println();
        System.out.printf("Execution Time (totalDurasi)         : %,d ns  /  %.4f ms%n",
                elapsedTotalNs, elapsedTotalNs / 1_000_000.0);
        System.out.printf("Execution Time (tampilkanMundur)     : %,d ns  /  %.4f ms%n",
                elapsedMundurNs, elapsedMundurNs / 1_000_000.0);
        System.out.printf("Execution Time (cariDurasiTerpanjang): %,d ns  /  %.4f ms%n",
                elapsedMaxNs, elapsedMaxNs / 1_000_000.0);

        // ============================================================
        // BAGIAN 2 — Eksperimen perbandingan n = 3, 5, 10
        // ============================================================
        System.out.println();
        System.out.println("=== EKSPERIMEN PERBANDINGAN WAKTU EKSEKUSI ===");

        // Simpan hasil tiap ukuran untuk tabel akhir
        long[][] hasil = new long[ukuranEksperimen.length][3];

        for (int k = 0; k < ukuranEksperimen.length; k++) {
            int sz = ukuranEksperimen[k];
            Lagu[] sub = new Lagu[sz];
            for (int i = 0; i < sz; i++)
                sub[i] = pool[i];

            // --- totalDurasi ---
            long s1 = System.nanoTime();
            double tot = totalDurasi(sub, sz);
            long ns1 = System.nanoTime() - s1;

            // --- tampilkanMundur (output ditekan, hanya ukur waktu) ---
            // Redirect output ke null stream agar tidak mengotori tampilan
            java.io.PrintStream out = System.out;
            System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
                public void write(int b) {
                } // buang output
            }));
            long s2 = System.nanoTime();
            tampilkanMundur(sub, sz - 1);
            long ns2 = System.nanoTime() - s2;
            System.setOut(out); // kembalikan output normal

            // --- cariDurasiTerpanjang ---
            long s3 = System.nanoTime();
            double mx = cariDurasiTerpanjang(sub, 0);
            cariLaguDenganDurasi(sub, sz - 1, mx);
            long ns3 = System.nanoTime() - s3;

            hasil[k][0] = ns1;
            hasil[k][1] = ns2;
            hasil[k][2] = ns3;

            // Detail per run
            System.out.printf("--- n = %d ---%n", sz);
            System.out.printf("  totalDurasi()          : %,6d ns  /  %.4f ms%n", ns1, ns1 / 1_000_000.0);
            System.out.printf("  tampilkanMundur()      : %,6d ns  /  %.4f ms%n", ns2, ns2 / 1_000_000.0);
            System.out.printf("  cariDurasiTerpanjang() : %,6d ns  /  %.4f ms%n", ns3, ns3 / 1_000_000.0);
            System.out.println();
        }

        // ============================================================
        // TABEL PERBANDINGAN AKHIR (Untuk tugas no 3, kami buat testing langsung hingga
        // berkali kali)
        // ============================================================
        System.out.println("=== TABEL PERBANDINGAN WAKTU EKSEKUSI ===");
        System.out.println("+----------------+---------------------+---------------------+-------------------------+");
        System.out.println("| Jumlah Lagu(n) |   totalDurasi()     |  tampilkanMundur()  | cariDurasiTerpanjang()  |");
        System.out.println("+----------------+---------------------+---------------------+-------------------------+");
        for (int k = 0; k < ukuranEksperimen.length; k++) {
            System.out.printf("| %-14d | %,8d ns / %.2f ms | %,8d ns / %.2f ms | %,8d ns / %.2f ms      |%n",
                    ukuranEksperimen[k],
                    hasil[k][0], hasil[k][0] / 1_000_000.0,
                    hasil[k][1], hasil[k][1] / 1_000_000.0,
                    hasil[k][2], hasil[k][2] / 1_000_000.0);
        }
        System.out.println("+----------------+---------------------+---------------------+-------------------------+");
    }
}
