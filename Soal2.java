// Import Locale biar angka desimal rata-rata tetap pakai titik (76.0) kayak di contoh soal
import java.util.Locale;
// Import Scanner buat fitur menu interaktif tambahan setelah laporan Andi tampil
import java.util.Scanner;

// Class utama Soal2 buat ngitung dan nganalisis nilai kuis praktikum Andi
public class Soal2 {

    // Ambang batas lulus sesuai ketentuan soal yaitu minimal 70
    private static final double BATAS_LULUS = 70.0;
    // Batas nilai paling kecil buat validasi input manual nanti
    private static final int NILAI_MINIMAL = 0;
    // Batas nilai paling besar buat validasi input manual nanti
    private static final int NILAI_MAKSIMAL = 100;
    // Lebar maksimal grafik batang ASCII biar semua bar nilai rata dan sejajar
    private static final int PANJANG_BAR_MAKSIMAL = 20;

    // Method main buat langsung jalanin analisis nilai Andi lalu nawarin menu tambahan
    public static void main(String[] args) {
        // Simpan kelima nilai kuis Andi di dalam array sesuai instruksi soal
        int[] nilaiKuisAndi = {70, 85, 90, 60, 75};
        // Siapkan Scanner buat baca pilihan menu tambahan dari keyboard
        Scanner scanner = new Scanner(System.in);

        // Tampilkan judul aplikasi di bagian atas biar outputnya enak dilihat
        cetakHeaderAplikasi();
        // Langsung hitung dan tampilkan laporan nilai Andi pas program pertama kali jalan
        tampilkanAnalisisNilai("Andi", nilaiKuisAndi);

        // Penanda loop buat jalanin menu tambahan sampai user pilih keluar
        boolean berjalan = true;
        // Tampilkan menu berulang kali selama user belum milih opsi 0
        while (berjalan) {
            // Tampilkan daftar fitur tambahan yang bisa dicoba user
            cetakMenuTambahan();
            // Baca pilihan menu 0-3 dengan validasi biar nggak crash kalau salah ketik
            int pilihan = bacaIntDalamRentang(scanner, "Pilih menu (0-3) : ", 0, 3);
            // Langsung keluar dari loop kalau input udah habis (misal jalan tanpa interaksi)
            if (pilihan == -1) {
                // Hentikan loop menu dengan rapi
                break;
            }

            // Opsi 1 buat masukin dan nganalisis nilai mahasiswa lain secara manual
            if (pilihan == 1) {
                // Panggil alur input nilai baru lalu tampilkan analisis lengkapnya
                jalankanInputNilaiBaru(scanner);
            }
            // Opsi 2 buat simulasi naikkin nilai kuis Andi yang paling rendah
            else if (pilihan == 2) {
                // Jalanin simulasi perbaikan tanpa ngerusak array nilai asli milik Andi
                simulasiPerbaikanNilai(scanner, nilaiKuisAndi);
            }
            // Opsi 3 buat nampilin ulang laporan asli nilai Andi kapan aja
            else if (pilihan == 3) {
                // Cetak lagi analisis lengkap dari array default nilai Andi
                tampilkanAnalisisNilai("Andi", nilaiKuisAndi);
            }
            // Opsi 0 berarti user udah selesai dan mau keluar dari program
            else {
                // Ubah penanda jadi false supaya keluar dari perulangan
                berjalan = false;
            }
        }

        // Pesan penutup santai sebelum program berhenti
        System.out.println("\nProgram analisis nilai kuis selesai. Tetap semangat belajar!");
        // Tutup Scanner biar resource input dilepas dengan bersih
        scanner.close();
    }

    // Method header buat nampilin judul program biar kelihatan rapi
    private static void cetakHeaderAplikasi() {
        // Garis pembatas atas judul
        System.out.println("=========================================================");
        // Teks judul program analisis nilai kuis
        System.out.println("         ANALISIS NILAI KUIS PRAKTIKUM                   ");
        // Garis pembatas bawah judul
        System.out.println("=========================================================");
    }

    // Method inti buat ngitung total, rata-rata, tertinggi, terendah, status lulus, plus grafik nilainya
    private static void tampilkanAnalisisNilai(String namaMahasiswa, int[] daftarNilai) {
        // Mulai total dari 0 sebelum semua nilai di array dijumlahkan
        int totalNilai = 0;
        // Ambil elemen pertama jadi nilai tertinggi awal biar pembandingannya selalu akurat
        int nilaiTertinggi = daftarNilai[0];
        // Catat posisi kuis tertinggi biar nanti bisa dikasih tahu kuis nomor berapa
        int indeksTertinggi = 0;
        // Ambil elemen pertama juga buat nilai terendah awal supaya nggak pakai angka tebakan
        int nilaiTerendah = daftarNilai[0];
        // Catat posisi kuis terendah biar ketahuan kuis mana yang perlu diperbaiki
        int indeksTerendah = 0;
        // Hitung berapa banyak kuis yang nilainya udah nyampe 70 ke atas
        int jumlahKuisTuntas = 0;

        // Tampilkan nama pemilik nilai dan jumlah kuis yang lagi dihitung
        System.out.println("\nLaporan Nilai Kuis: " + namaMahasiswa + " (" + daftarNilai.length + " Kuis)");
        // Garis pemisah atas tabel rincian
        System.out.println("---------------------------------------------------------");
        // Header kolom tabel supaya data per kuis gampang dibaca
        System.out.println("Kuis   | Nilai | Grade | Status   | Grafik Nilai");
        // Garis pemisah antara judul kolom sama isi data kuis
        System.out.println("---------------------------------------------------------");

        // Loop semua elemen array pakai for buat ngejumlahin nilai sekaligus cari max dan min
        for (int i = 0; i < daftarNilai.length; i++) {
            // Simpan nilai kuis sekarang ke variabel sementara biar kodenya lebih enak dibaca
            int nilaiSekarang = daftarNilai[i];
            // Tambahkan nilai kuis sekarang ke total buat modal ngitung rata-rata
            totalNilai += nilaiSekarang;

            // Cek apakah nilai sekarang lebih gede dari rekor tertinggi sementara
            if (nilaiSekarang > nilaiTertinggi) {
                // Update nilai tertinggi pakai skor yang lebih besar ini
                nilaiTertinggi = nilaiSekarang;
                // Simpan juga indeksnya biar tahu kuis ke berapa
                indeksTertinggi = i;
            }

            // Cek apakah nilai sekarang lebih kecil dari rekor terendah sementara
            if (nilaiSekarang < nilaiTerendah) {
                // Update nilai terendah pakai skor yang lebih kecil ini
                nilaiTerendah = nilaiSekarang;
                // Simpan juga indeksnya buat info evaluasi nanti
                indeksTerendah = i;
            }

            // Siapkan label status buat masing-masing kuis
            String statusKuis;
            // Cek apakah kuis ini udah tembus batas minimal 70
            if (nilaiSekarang >= BATAS_LULUS) {
                // Tandai tuntas kalau nilainya udah cukup
                statusKuis = "Tuntas";
                // Tambah hitungan kuis yang tuntas buat ringkasan akhir
                jumlahKuisTuntas++;
            }
            // Kalau masih di bawah 70, tandai kurang biar kelihatan perlu belajar lagi di bagian ini
            else {
                // Label status kurang buat kuis di bawah batas lulus
                statusKuis = "Kurang";
            }

            // Cari predikat huruf (A-E) buat nilai kuis ini
            String gradeKuis = tentukanPredikat(nilaiSekarang);
            // Bikin bar grafik ASCII biar perbandingan skor antar kuis langsung kelihatan visualnya
            String grafikBar = buatGrafikBatang(nilaiSekarang);
            // Cetak satu baris data kuis dengan jarak kolom yang sejajar
            System.out.printf("Kuis %-2d| %5d |   %s   | %-8s | %s%n", i + 1, nilaiSekarang, gradeKuis, statusKuis, grafikBar);
        }

        // Garis penutup bawah tabel rincian kuis
        System.out.println("---------------------------------------------------------");

        // Hitung rata-rata pakai cast double biar angka desimalnya nggak kepotong
        double rataRata = (double) totalNilai / daftarNilai.length;
        // Siapkan variabel buat status akhir lulus atau remedial
        String statusAkhir;
        // Cek apakah rata-rata udah minimal 70 sesuai syarat kelulusan di soal
        if (rataRata >= BATAS_LULUS) {
            // Status Lulus kalau rata-ratanya udah aman di 70 ke atas
            statusAkhir = "Lulus";
        }
        // Kalau rata-ratanya masih kurang dari 70, berarti kena remedial
        else {
            // Status Remedial buat rata-rata di bawah 70
            statusAkhir = "Remedial";
        }

        // Tentukan grade akhir dari nilai rata-rata keseluruhan
        String predikatAkhir = tentukanPredikat(rataRata);
        // Ambil arti dari grade hurufnya biar infonya makin jelas
        String keteranganMutu = tentukanKeteranganMutu(predikatAkhir);
        // Hitung selisih nilai tertinggi dan terendah buat lihat seberapa stabil nilainya
        int rentangNilai = nilaiTertinggi - nilaiTerendah;

        // Tampilkan rata-rata dengan 1 angka di belakang koma pakai titik biar sama persis kayak contoh soal
        System.out.printf(Locale.US, "Rata-rata      : %.1f%n", rataRata);
        // Tampilkan nilai tertinggi lengkap sama nomor kuisnya
        System.out.println("Nilai tertinggi: " + nilaiTertinggi + " (Kuis " + (indeksTertinggi + 1) + ")");
        // Tampilkan nilai terendah lengkap sama nomor kuisnya
        System.out.println("Nilai terendah : " + nilaiTerendah + " (Kuis " + (indeksTerendah + 1) + ")");
        // Tampilkan status akhir Lulus atau Remedial sesuai ketentuan soal
        System.out.println("Status         : " + statusAkhir);
        // Garis pemisah buat bagian statistik pelengkap
        System.out.println("---------------------------------------------------------");
        // Tampilkan jumlah total nilai dari skor maksimal yang mungkin diraih
        System.out.println("Total nilai    : " + totalNilai + " dari " + (daftarNilai.length * NILAI_MAKSIMAL));
        // Tampilkan grade akhir beserta keterangannya
        System.out.println("Predikat akhir : " + predikatAkhir + " (" + keteranganMutu + ")");
        // Tampilkan rasio berapa kuis yang udah tuntas dari keseluruhan kuis
        System.out.println("Kuis tuntas    : " + jumlahKuisTuntas + " dari " + daftarNilai.length + " kuis");
        // Tampilkan selisih nilai tertinggi dan terendah
        System.out.println("Rentang nilai  : " + rentangNilai + " poin");
        // Kasih saran belajar yang pas sesuai hasil analisisnya
        cetakRekomendasi(rataRata, jumlahKuisTuntas, daftarNilai.length, indeksTerendah, nilaiTerendah, totalNilai);
        // Garis penutup bawah laporan
        System.out.println("=========================================================");
    }

    // Method buat ngasih saran belajar berdasarkan hasil lulus, remedial, atau kuis yang masih kurang
    private static void cetakRekomendasi(double rataRata, int jumlahTuntas, int jumlahKuis, int indeksTerendah, int nilaiTerendah, int totalNilai) {
        // Kalau belum lulus, hitungin sekalian butuh tambah berapa poin biar bisa lulus
        if (rataRata < BATAS_LULUS) {
            // Total poin minimal yang dibutuhin supaya rata-ratanya tembus 70
            int targetTotalPoin = (int) Math.ceil(BATAS_LULUS * jumlahKuis);
            // Selisih poin yang masih harus dikejar
            int selisihPoin = targetTotalPoin - totalNilai;
            // Tampilkan rekomendasi angka poin kekurangannya biar jelas target perbaikannya
            System.out.println("Rekomendasi    : Perlu tambahan minimal " + selisihPoin + " poin total untuk lulus.");
        }
        // Kalau udah lulus tapi masih ada kuis yang di bawah 70, ingetin buat review kuis itu
        else if (jumlahTuntas < jumlahKuis) {
            // Sarankan review ulang materi di kuis yang nilainya paling rendah
            System.out.println("Rekomendasi    : Sudah lulus, namun tinjau ulang materi Kuis " + (indeksTerendah + 1) + " (" + nilaiTerendah + ").");
        }
        // Kalau lulus dan semua kuisnya tuntas, kasih apresiasi aja
        else {
            // Pesan semangat karena seluruh kuis nilainya udah aman semua
            System.out.println("Rekomendasi    : Performa konsisten dan semua kuis tuntas, pertahankan!");
        }
    }

    // Method buat konversi skor angka ke grade huruf A sampai E
    private static String tentukanPredikat(double nilai) {
        // Skor 85 ke atas langsung masuk kategori A
        if (nilai >= 85.0) {
            // Balikin grade A buat nilai sangat baik
            return "A";
        }
        // Skor 75 sampai di bawah 85 masuk kategori B
        else if (nilai >= 75.0) {
            // Balikin grade B buat nilai baik
            return "B";
        }
        // Skor 70 sampai di bawah 75 masuk kategori C (batas aman lulus)
        else if (nilai >= 70.0) {
            // Balikin grade C buat nilai cukup
            return "C";
        }
        // Skor 55 sampai di bawah 70 masuk kategori D
        else if (nilai >= 55.0) {
            // Balikin grade D buat nilai kurang
            return "D";
        }
        // Di bawah 55 masuk kategori paling rendah yaitu E
        else {
            // Balikin grade E buat nilai sangat kurang
            return "E";
        }
    }

    // Method buat nerjemahin huruf grade jadi keterangan kata biar langsung paham artinya
    private static String tentukanKeteranganMutu(String predikat) {
        // Cek apakah gradenya A
        if (predikat.equals("A")) {
            // Arti dari grade A adalah Sangat Baik
            return "Sangat Baik";
        }
        // Cek apakah gradenya B
        else if (predikat.equals("B")) {
            // Arti dari grade B adalah Baik
            return "Baik";
        }
        // Cek apakah gradenya C
        else if (predikat.equals("C")) {
            // Arti dari grade C adalah Cukup
            return "Cukup";
        }
        // Cek apakah gradenya D
        else if (predikat.equals("D")) {
            // Arti dari grade D adalah Kurang
            return "Kurang";
        }
        // Selain A sampai D berarti gradenya E
        else {
            // Arti dari grade E adalah Sangat Kurang
            return "Sangat Kurang";
        }
    }

    // Method buat bikin grafik batang ASCII biar tampilan nilai tiap kuis lebih menarik
    private static String buatGrafikBatang(int nilai) {
        // Hitung berapa banyak tanda # yang harus diisi sesuai proporsi nilai terhadap 100
        int jumlahIsi = (int) Math.round((double) nilai / NILAI_MAKSIMAL * PANJANG_BAR_MAKSIMAL);
        // Pakai StringBuilder biar nyusun teks di dalam loop lebih ringan dan rapi
        StringBuilder batang = new StringBuilder("[");
        // Loop sepanjang lebar bar buat ngisi tanda # dan spasi sisanya
        for (int i = 0; i < PANJANG_BAR_MAKSIMAL; i++) {
            // Kalau posisi sekarang masih di bawah jumlahIsi, isi pakai pagar
            if (i < jumlahIsi) {
                // Tambah tanda # buat nunjukin porsi skornya
                batang.append("#");
            }
            // Sisanya diisi spasi biar panjang semua kotak bar tetap sama rata
            else {
                // Tambah spasi kosong supaya kurung tutupnya sejajar lurus
                batang.append(" ");
            }
        }
        // Tutup kotak grafik pakai kurung siku kanan
        batang.append("]");
        // Kembalikan string grafik batang yang siap dicetak di tabel
        return batang.toString();
    }

    // Method buat nampilin daftar pilihan menu tambahan
    private static void cetakMenuTambahan() {
        // Judul bagian menu tambahan
        System.out.println("\nMenu Tambahan:");
        // Opsi 1 buat input nilai kuis baru secara manual
        System.out.println(" 1. Analisis nilai kuis mahasiswa baru (input manual)");
        // Opsi 2 buat coba-coba naikkin kuis terendah Andi
        System.out.println(" 2. Simulasi perbaikan kuis terendah Andi");
        // Opsi 3 buat munculin lagi laporan nilai default Andi
        System.out.println(" 3. Tampilkan ulang analisis nilai Andi");
        // Opsi 0 buat nutup program
        System.out.println(" 0. Keluar");
    }

    // Method buat input manual data kuis mahasiswa lain kalau mau coba-coba di luar data Andi
    private static void jalankanInputNilaiBaru(Scanner scanner) {
        // Minta nama mahasiswa yang mau dihitung nilainya
        System.out.print("\nNama mahasiswa     : ");
        // Cek dulu masih ada input atau nggak biar nggak error kalau input putus
        if (!scanner.hasNextLine()) {
            // Langsung keluar dari method karena input udah selesai
            return;
        }
        // Ambil nama yang diketik user lalu bersihin spasi di ujung-ujungnya
        String nama = scanner.nextLine().trim();
        // Kalau user langsung pencet Enter tanpa isi nama, pakai nama default aja
        if (nama.isEmpty()) {
            // Kasih nama umum biar judul laporannya tetap kelihatan bagus
            nama = "Mahasiswa";
        }

        // Minta jumlah kuisnya, dibatasi 1-20 biar ukuran array-nya masih wajar
        int jumlahKuis = bacaIntDalamRentang(scanner, "Jumlah kuis (1-20) : ", 1, 20);
        // Batalin proses kalau aliran input tiba-tiba selesai
        if (jumlahKuis == -1) {
            // Balik ke menu utama tanpa bikin array
            return;
        }

        // Bikin array baru dengan panjang sesuai jumlah kuis yang dimasukin user
        int[] nilaiBaru = new int[jumlahKuis];
        // Minta satu per satu nilai kuisnya dengan validasi 0 sampai 100
        for (int i = 0; i < jumlahKuis; i++) {
            // Baca nilai kuis ke-(i+1) yang valid antara 0 sampai 100
            int skor = bacaIntDalamRentang(scanner, "Nilai Kuis " + (i + 1) + " (0-100): ", NILAI_MINIMAL, NILAI_MAKSIMAL);
            // Stop kalau input tiba-tiba habis di tengah jalan
            if (skor == -1) {
                // Balik ke menu biar data yang belum lengkap nggak ikut dihitung
                return;
            }
            // Simpan nilai valid ke array di indeks sekarang
            nilaiBaru[i] = skor;
        }

        // Pakai method analisis yang sama biar laporan mahasiswa baru sama rapinya
        tampilkanAnalisisNilai(nama, nilaiBaru);
    }

    // Method simulasi buat lihat efeknya ke rata-rata kalau kuis terendah Andi diperbaiki
    private static void simulasiPerbaikanNilai(Scanner scanner, int[] nilaiAsli) {
        // Bikin array salinan supaya data nilai asli Andi nggak ikut berubah
        int[] nilaiSimulasi = new int[nilaiAsli.length];
        // Mulai cari indeks kuis terendah dari elemen pertama
        int indeksTerendah = 0;
        // Hitung juga total nilai asli buat bandingin rata-rata sebelum dan sesudah
        int totalAsli = 0;

        // Salin semua nilai ke array simulasi sekalian cari kuis mana yang paling rendah
        for (int i = 0; i < nilaiAsli.length; i++) {
            // Copy nilai ke array simulasi biar aman diutak-atik
            nilaiSimulasi[i] = nilaiAsli[i];
            // Jumlahkan nilai asli buat ngitung rata-rata awal
            totalAsli += nilaiAsli[i];
            // Cek apakah kuis di indeks ini lebih rendah dari yang sementara tercatat
            if (nilaiAsli[i] < nilaiAsli[indeksTerendah]) {
                // Update posisi kuis terendah yang mau disimulasikan
                indeksTerendah = i;
            }
        }

        // Kasih tahu user kuis mana yang paling rendah sebelum minta target skor barunya
        System.out.println("\nKuis terendah Andi saat ini: Kuis " + (indeksTerendah + 1) + " dengan nilai " + nilaiAsli[indeksTerendah]);
        // Minta target nilai perbaikan yang valid antara 0 sampai 100
        int targetNilai = bacaIntDalamRentang(scanner, "Masukkan target nilai perbaikan (0-100): ", NILAI_MINIMAL, NILAI_MAKSIMAL);
        // Batalin simulasi kalau inputnya habis
        if (targetNilai == -1) {
            // Balik ke menu utama
            return;
        }

        // Ganti nilai kuis terendah di array salinan pakai angka target dari user
        nilaiSimulasi[indeksTerendah] = targetNilai;
        // Hitung rata-rata sebelum perbaikan sebagai pembanding
        double rataAwal = (double) totalAsli / nilaiAsli.length;
        // Hitung rata-rata baru sesudah kuis terendah diganti target nilai
        double rataBaru = (double) (totalAsli - nilaiAsli[indeksTerendah] + targetNilai) / nilaiAsli.length;
        // Cari selisih perubahan rata-ratanya biar langsung kelihatan naik atau turun berapa poin
        double selisihRata = rataBaru - rataAwal;

        // Tampilkan ringkasan perubahan rata-rata sebelum dan sesudah simulasi
        System.out.printf(Locale.US, "Perubahan rata-rata: %.1f -> %.1f (%+.1f poin)%n", rataAwal, rataBaru, selisihRata);
        // Tampilkan laporan analisis lengkap dari hasil simulasi perbaikan tadi
        tampilkanAnalisisNilai("Andi (Simulasi Perbaikan)", nilaiSimulasi);
    }

    // Method validasi input angka bulat dalam rentang tertentu biar user nggak bisa bikin crash
    private static int bacaIntDalamRentang(Scanner scanner, String prompt, int batasBawah, int batasAtas) {
        // Ulang terus sampai user masukin angka bulat yang pas di dalam rentang
        while (true) {
            // Cetak label input tanpa pindah baris
            System.out.print(prompt);
            // Cek ketersediaan baris input biar aman kalau ketemu EOF
            if (!scanner.hasNextLine()) {
                // Balikin -1 sebagai tanda input habis
                return -1;
            }
            // Ambil teks input lalu hapus spasi di awal dan akhir
            String teksInput = scanner.nextLine().trim();
            // Coba ubah teks ke angka int secara aman
            try {
                // Konversi string angka jadi tipe int
                int nilai = Integer.parseInt(teksInput);
                // Cek apakah angkanya keluar dari rentang yang dibolehin
                if (nilai < batasBawah || nilai > batasAtas) {
                    // Kasih tahu user rentang yang bener biar bisa langsung dibenerin
                    System.out.println("Error: Nilai harus berada antara " + batasBawah + " sampai " + batasAtas + ".");
                }
                // Kalau udah pas, kembalikan nilainya
                else {
                    // Balikin angka yang udah tervalidasi ke pemanggil
                    return nilai;
                }
            }
            // Tangkap error kalau inputnya huruf, simbol, atau kosong
            catch (NumberFormatException e) {
                // Kasih pesan error yang jelas biar user masukin ulang angka bulat
                System.out.println("Error: Input harus berupa bilangan bulat yang valid.");
            }
        }
    }
}
