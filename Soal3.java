// Import DecimalFormat biar tarif dan total pendapatan tampil rapi dalam format Rupiah
import java.text.DecimalFormat;
// Import DecimalFormatSymbols supaya pemisah ribuan pakai titik sesuai kebiasaan di Indonesia
import java.text.DecimalFormatSymbols;
// Import Locale buat atur wilayah Indonesia tanpa warning deprecated
import java.util.Locale;
// Import Scanner buat fitur menu pencatatan motor tambahan buat Pak Joko
import java.util.Scanner;

// Class utama Soal3 buat program hitung biaya parkir kampus Pak Joko
public class Soal3 {

    // Tarif jam pertama ditaruh di konstanta biar aturan tarifnya rapi di satu tempat
    private static final int TARIF_JAM_PERTAMA = 3000;
    // Tarif tiap jam berikutnya sebesar Rp2.000 sesuai keterangan soal
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Batas maksimal biaya parkir per hari Rp15.000 supaya pengendara nggak bayar kebablasan
    private static final int BIAYA_MAKSIMAL = 15000;
    // Kapasitas maksimal data motor yang bisa dicatat dalam satu shift
    private static final int KAPASITAS_DATA = 100;

    // Method wajib hitungBiaya buat ngitung tarif parkir sesuai lama jamnya
    public static int hitungBiaya(int jam) {
        // Jaga-jaga kalau ada input jam 0 atau minus biar nggak ngembaliin tarif aneh
        if (jam <= 0) {
            // Langsung balikin 0 karena durasi parkirnya nggak valid
            return 0;
        }

        // Siapkan variabel buat nampung hasil hitungan biaya parkir
        int biaya;
        // Cek apakah motor cuma parkir 1 jam aja
        if (jam == 1) {
            // Kalau 1 jam, langsung kena tarif jam pertama Rp3.000
            biaya = TARIF_JAM_PERTAMA;
        }
        // Kalau lebih dari 1 jam, hitung tarif jam pertama plus sisa jamnya
        else {
            // Jam pertama Rp3.000 ditambah sisa jam dikali Rp2.000 per jam
            biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        }

        // Cek apakah total biayanya lewat dari batas maksimal harian Rp15.000
        if (biaya > BIAYA_MAKSIMAL) {
            // Potong biayanya mentok di Rp15.000 sesuai aturan tarif maksimal per hari
            biaya = BIAYA_MAKSIMAL;
        }

        // Kembalikan biaya akhir ke bagian kode yang manggil method ini
        return biaya;
    }

    // Method main buat proses 3 motor wajib dari soal lalu nyediain menu parkir tambahan
    public static void main(String[] args) {
        // Array buat nyimpen plat nomor motor yang dicatat di shift ini
        String[] daftarPlat = new String[KAPASITAS_DATA];
        // Array buat nyimpen lama parkir tiap motor biar gampang direkap ulang
        int[] daftarJam = new int[KAPASITAS_DATA];
        // Data durasi 3 motor wajib dari soal yaitu 1 jam, 4 jam, dan 10 jam
        int[] jamMotorWajib = {1, 4, 10};
        // Hitung berapa motor yang udah masuk ke catatan sistem
        int jumlahMotor = 0;
        // Tampung total pendapatan dari ketiga motor wajib
        int totalPendapatan = 0;

        // Tampilkan header dan rincian aturan tarif parkir di awal biar langsung jelas
        cetakInfoTarif();

        // Judul bagian rekap 3 motor awal sesuai contoh soal
        System.out.println("\nRekap Biaya Parkir Harian (Data Awal):");
        // Garis pemisah sebelum daftar 3 motor ditampilkan
        System.out.println("------------------------------------------------------");

        // Panggil method hitungBiaya berulang di dalam loop buat 3 motor tanpa copy-paste method
        for (int i = 0; i < jamMotorWajib.length; i++) {
            // Ambil durasi jam motor ke-(i+1) dari array soal
            int jam = jamMotorWajib[i];
            // Panggil ulang hitungBiaya dengan durasi jam yang beda-beda
            int biaya = hitungBiaya(jam);
            // Tambahkan biaya motor ini ke total pendapatan keseluruhan
            totalPendapatan += biaya;

            // Kasih tanda strip buat motor data awal yang belum pakai plat nomor
            daftarPlat[jumlahMotor] = "-";
            // Simpan durasi motor ini ke array riwayat biar ikut tampil pas buka rekap lengkap
            daftarJam[jumlahMotor] = jam;
            // Tambah hitungan motor yang udah tercatat
            jumlahMotor++;

            // Cetak baris biaya tiap motor plus info hematnya kalau kena tarif maksimal
            cetakBarisMotor(i + 1, daftarPlat[i], jam, biaya);
        }

        // Garis pemisah sebelum baris total pendapatan
        System.out.println("------------------------------------------------------");
        // Tampilkan total pendapatan dari ketiga motor pakai format Rupiah yang rapi
        System.out.println("Total pendapatan : " + formatRupiah(totalPendapatan));
        // Kasih tambahan info rata-rata biaya per motor biar rekapnya makin informatif
        System.out.println("Rata-rata biaya  : " + formatRupiah(totalPendapatan / jamMotorWajib.length) + " / motor");
        // Garis penutup bawah rekap awal
        System.out.println("======================================================");

        // Siapkan Scanner buat jalanin menu operasional parkir tambahan
        Scanner scanner = new Scanner(System.in);
        // Penanda loop biar menu terus muncul sampai Pak Joko pilih keluar
        boolean berjalan = true;

        // Ulangi tampilan menu selama program masih dipakai
        while (berjalan) {
            // Tampilkan daftar menu sistem parkir yang tersedia
            cetakMenuParkir();
            // Baca pilihan menu 0-3 pakai validasi biar aman dari salah ketik
            int pilihan = bacaIntDalamRentang(scanner, "Pilih menu (0-3) : ", 0, 3);
            // Keluar dengan aman kalau input habis tanpa interaksi lanjutan
            if (pilihan == -1) {
                // Hentikan loop menu biar program langsung tutup rapi
                break;
            }

            // Opsi 1 buat nyatet motor baru yang parkir sekaligus cetak karcisnya
            if (pilihan == 1) {
                // Cek dulu apakah slot penyimpanan shift hari ini masih muat
                if (jumlahMotor >= KAPASITAS_DATA) {
                    // Kasih tahu kalau kapasitas catatannya udah mentok
                    System.out.println("Info: Kapasitas pencatatan shift hari ini sudah penuh.");
                }
                // Kalau slot masih ada, lanjut input data motor barunya
                else {
                    // Minta plat nomor motor biar gampang dibedain di daftar rekap
                    String platBaru = bacaPlatNomor(scanner);
                    // Batalin proses kalau input tiba-tiba berakhir
                    if (platBaru == null) {
                        // Keluar dari loop menu dengan aman
                        break;
                    }
                    // Minta lama parkirnya dengan validasi 1 sampai 24 jam
                    int jamBaru = bacaIntDalamRentang(scanner, "Lama parkir (1-24 jam): ", 1, 24);
                    // Stop kalau input habis sebelum durasi sempat terbaca
                    if (jamBaru == -1) {
                        // Keluar dari loop menu biar nggak nyimpen data setengah jadi
                        break;
                    }
                    // Hitung biaya motor baru pakai method hitungBiaya yang sama biar konsisten
                    int biayaBaru = hitungBiaya(jamBaru);
                    // Simpan plat nomor ke array riwayat
                    daftarPlat[jumlahMotor] = platBaru;
                    // Simpan durasi jam ke array riwayat
                    daftarJam[jumlahMotor] = jamBaru;
                    // Naikkin jumlah motor yang udah tercatat
                    jumlahMotor++;
                    // Cetak karcis parkir buat motor baru ini sebagai bukti bayar
                    cetakKarcisParkir(jumlahMotor, platBaru, jamBaru, biayaBaru);
                }
            }
            // Opsi 2 buat lihat semua motor yang udah tercatat beserta total pendapatan terbaru
            else if (pilihan == 2) {
                // Panggil method rekap lengkap buat ngitung dan nampilin semua data
                cetakRekapLengkap(daftarPlat, daftarJam, jumlahMotor);
            }
            // Opsi 3 buat lihat tabel tarif parkir 1 sampai 12 jam biar gampang ngecek harga
            else if (pilihan == 3) {
                // Tampilkan simulasi tarif 1 sampai 12 jam pakai hitungBiaya
                cetakTabelSimulasiTarif(12);
            }
            // Opsi 0 berarti Pak Joko udah selesai dan mau tutup program
            else {
                // Set penanda jadi false biar keluar dari loop menu
                berjalan = false;
            }
        }

        // Salam penutup buat Pak Joko sebelum program berhenti
        System.out.println("\nTerima kasih, Pak Joko. Sistem parkir kampus ditutup.");
        // Tutup Scanner supaya resource input dilepas dengan benar
        scanner.close();
    }

    // Method buat nampilin header dan aturan tarif parkir biar langsung kelihatan di awal
    private static void cetakInfoTarif() {
        // Garis pembatas atas header
        System.out.println("======================================================");
        // Judul program parkir kampus Pak Joko
        System.out.println("           SISTEM PARKIR KAMPUS PAK JOKO              ");
        // Garis pemisah antara judul dan rincian tarif
        System.out.println("======================================================");
        // Tampilkan tarif jam pertama dalam format Rupiah
        System.out.println(" Tarif jam pertama    : " + formatRupiah(TARIF_JAM_PERTAMA));
        // Tampilkan tarif untuk tiap jam tambahan berikutnya
        System.out.println(" Tarif jam berikutnya : " + formatRupiah(TARIF_JAM_BERIKUTNYA) + " / jam");
        // Tampilkan batas tarif maksimal per hari sesuai ketentuan
        System.out.println(" Biaya maksimal/hari  : " + formatRupiah(BIAYA_MAKSIMAL));
        // Garis penutup bawah header
        System.out.println("======================================================");
    }

    // Method buat nyetak satu baris info motor supaya formatnya seragam di rekap awal dan rekap lengkap
    private static void cetakBarisMotor(int nomorUrut, String platNomor, int jam, int biaya) {
        // Hitung tarif normal tanpa batas atas biar tahu apakah motor ini dapat penghematan cap maksimal
        int tarifNormal = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        // Siapkan catatan tambahan yang kosong dulu kalau nggak kena batas maksimal
        String catatanCap = "";
        // Cek apakah tarif normalnya lebih gede dari biaya akhir gara-gara kena cap Rp15.000
        if (tarifNormal > biaya) {
            // Hitung selisihnya buat kasih tahu pengendara hemat berapa dari aturan tarif maksimal
            int hemat = tarifNormal - biaya;
            // Susun label catatan penghematannya biar tampil informatif
            catatanCap = " [Maksimal, hemat " + formatRupiah(hemat) + "]";
        }

        // Kalau nggak ada plat nomor (data 3 motor awal), pakai format ringkas sesuai contoh soal
        if (platNomor.equals("-")) {
            // Susun teks label motor dan durasi biar posisi titik duanya sejajar sama Total pendapatan
            String labelMotor = "Motor " + nomorUrut + " (" + jam + " jam)";
            // Cetak baris motor dengan jarak rata kiri 16 karakter biar rapi banget
            System.out.printf("%-16s : %s%s%n", labelMotor, formatRupiah(biaya), catatanCap);
        }
        // Kalau ada plat nomor dari menu input baru, tampilkan sekalian plat nomornya
        else {
            // Cetak nomor urut, plat nomor, lama parkir, dan biayanya
            System.out.printf("Motor %d [%s] (%d jam) : %s%s%n", nomorUrut, platNomor, jam, formatRupiah(biaya), catatanCap);
        }
    }

    // Method buat nyetak karcis parkir mini tiap kali ada motor baru yang dicatat
    private static void cetakKarcisParkir(int nomorMotor, String platNomor, int jam, int biaya) {
        // Garis bingkai atas karcis
        System.out.println("\n+----------------------------------------------------+");
        // Judul karcis parkir kampus
        System.out.println("|              KARCIS PARKIR KAMPUS                  |");
        // Garis pemisah di bawah judul karcis
        System.out.println("+----------------------------------------------------+");
        // Tampilkan nomor urut motor pada shift ini
        System.out.println(" No. Motor   : #" + nomorMotor);
        // Tampilkan plat nomor kendaraan yang masuk
        System.out.println(" Plat Nomor  : " + platNomor);
        // Tampilkan lama parkir dalam jam
        System.out.println(" Durasi      : " + jam + " jam");
        // Tampilkan total biaya parkir yang harus dibayar
        System.out.println(" Biaya Parkir: " + formatRupiah(biaya));
        // Garis penutup bawah karcis
        System.out.println("+----------------------------------------------------+");
    }

    // Method buat nampilin semua transaksi yang udah masuk sekaligus total pendapatan terkini
    private static void cetakRekapLengkap(String[] daftarPlat, int[] daftarJam, int jumlahMotor) {
        // Akumulator buat ngitung ulang total pendapatan semua motor
        int totalPendapatan = 0;
        // Akumulator buat ngitung total jam parkir semua motor
        int totalJam = 0;

        // Garis pembatas atas rekap lengkap
        System.out.println("\n======================================================");
        // Judul rekap lengkap plus info berapa motor yang udah tercatat
        System.out.println("    REKAP SELURUH PARKIR (" + jumlahMotor + " MOTOR TERCATAT)");
        // Garis pemisah bawah judul rekap
        System.out.println("======================================================");

        // Loop semua motor tercatat lalu hitung biayanya pakai method hitungBiaya
        for (int i = 0; i < jumlahMotor; i++) {
            // Ambil durasi jam motor ke-i dari array
            int jam = daftarJam[i];
            // Panggil lagi hitungBiaya biar aturan tarifnya tetap satu sumber
            int biaya = hitungBiaya(jam);
            // Tambah biaya motor ini ke total pendapatan
            totalPendapatan += biaya;
            // Tambah durasi motor ini ke total jam
            totalJam += jam;
            // Cetak baris rincian untuk motor ke-(i+1)
            cetakBarisMotor(i + 1, daftarPlat[i], jam, biaya);
        }

        // Garis pemisah sebelum bagian ringkasan total
        System.out.println("------------------------------------------------------");
        // Tampilkan total pendapatan terkini dari semua motor
        System.out.println("Total pendapatan : " + formatRupiah(totalPendapatan));
        // Tampilkan total akumulasi jam parkir semua motor
        System.out.println("Total durasi     : " + totalJam + " jam");
        // Tampilkan rata-rata pendapatan per motor sebagai info tambahan
        System.out.println("Rata-rata biaya  : " + formatRupiah(totalPendapatan / jumlahMotor) + " / motor");
        // Garis penutup bawah rekap lengkap
        System.out.println("======================================================");
    }

    // Method buat nampilin tabel referensi tarif dari 1 sampai jamMaksimal biar kelihatan kapan kena cap
    private static void cetakTabelSimulasiTarif(int jamMaksimal) {
        // Garis atas tabel simulasi tarif
        System.out.println("\n======================================================");
        // Judul tabel simulasi tarif parkir
        System.out.println("        SIMULASI TARIF PARKIR (1 - " + jamMaksimal + " JAM)");
        // Garis pemisah bawah judul tabel
        System.out.println("======================================================");
        // Judul kolom tabel biar datanya gampang dibaca
        System.out.println(" Durasi   | Biaya Parkir | Keterangan");
        // Garis pemisah antara header kolom dan isi tabel
        System.out.println("------------------------------------------------------");

        // Panggil hitungBiaya dari jam 1 sampai jamMaksimal buat nunjukin reusabilitas method
        for (int jam = 1; jam <= jamMaksimal; jam++) {
            // Hitung biaya buat durasi jam sekarang lewat method hitungBiaya
            int biaya = hitungBiaya(jam);
            // Siapkan label status tarif buat jam ini
            String keterangan;
            // Cek apakah biayanya udah mentok di batas maksimal Rp15.000
            if (biaya == BIAYA_MAKSIMAL) {
                // Tandai sebagai Tarif Maksimal karena udah kena cap harian
                keterangan = "Tarif Maksimal";
            }
            // Kalau masih di bawah Rp15.000 berarti masih ikut hitungan normal
            else {
                // Tandai sebagai Tarif Normal
                keterangan = "Tarif Normal";
            }
            // Cetak satu baris simulasi tarif biar tiap kolomnya lurus sejajar
            System.out.printf(" %2d jam   | %-12s | %s%n", jam, formatRupiah(biaya), keterangan);
        }

        // Garis penutup bawah tabel simulasi tarif
        System.out.println("======================================================");
    }

    // Method buat nampilin daftar pilihan menu sistem parkir
    private static void cetakMenuParkir() {
        // Judul bagian menu
        System.out.println("\nMenu Sistem Parkir:");
        // Opsi 1 buat masukin data parkir motor baru
        System.out.println(" 1. Catat transaksi parkir motor baru");
        // Opsi 2 buat lihat rekap seluruh motor dan pendapatan
        System.out.println(" 2. Lihat rekap seluruh motor & total pendapatan");
        // Opsi 3 buat buka tabel simulasi tarif 1 sampai 12 jam
        System.out.println(" 3. Lihat tabel simulasi tarif (1 - 12 jam)");
        // Opsi 0 buat keluar dari program
        System.out.println(" 0. Keluar");
    }

    // Method buat baca plat nomor terus ubah ke huruf kapital biar catatannya seragam
    private static String bacaPlatNomor(Scanner scanner) {
        // Minta input plat nomor kendaraan dari user
        System.out.print("\nPlat nomor (contoh: BK 1234 AB): ");
        // Cek dulu masih ada baris input atau nggak biar aman dari EOF
        if (!scanner.hasNextLine()) {
            // Balikin null kalau aliran input udah selesai
            return null;
        }
        // Baca input lalu buang spasi berlebih dan ubah jadi huruf kapital semua
        String plat = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
        // Kalau user nggak isi plat nomor, kasih label default aja biar nggak kosong
        if (plat.isEmpty()) {
            // Pakai label TANPA-PLAT supaya tetap rapi di karcis dan rekap
            return "TANPA-PLAT";
        }
        // Kembalikan plat nomor yang udah dibersihin
        return plat;
    }

    // Method validasi angka bulat dalam rentang tertentu biar input aneh nggak bikin program crash
    private static int bacaIntDalamRentang(Scanner scanner, String prompt, int batasBawah, int batasAtas) {
        // Ulang terus sampai user masukin angka bulat yang bener dan sesuai rentang
        while (true) {
            // Tampilkan prompt input di baris yang sama
            System.out.print(prompt);
            // Cek dulu masih ada input atau nggak biar aman saat nggak ada input interaktif
            if (!scanner.hasNextLine()) {
                // Balikin -1 sebagai tanda input habis
                return -1;
            }
            // Ambil teks input lalu bersihin spasi di tepi kiri dan kanan
            String teksInput = scanner.nextLine().trim();
            // Coba ubah teks jadi angka int sambil jaga-jaga dari karakter ilegal
            try {
                // Konversi string jadi bilangan bulat
                int nilai = Integer.parseInt(teksInput);
                // Cek apakah angkanya di luar rentang yang dibolehin
                if (nilai < batasBawah || nilai > batasAtas) {
                    // Kasih pesan error biar user langsung tahu batas angka yang bener
                    System.out.println("Error: Masukkan angka antara " + batasBawah + " sampai " + batasAtas + ".");
                }
                // Kalau udah valid, langsung kembalikan nilainya
                else {
                    // Balikin angka yang udah lolos validasi
                    return nilai;
                }
            }
            // Tangkap error kalau inputnya berupa huruf, simbol, atau kosong
            catch (NumberFormatException e) {
                // Minta user masukin angka bulat aja tanpa bikin program berhenti paksa
                System.out.println("Error: Input harus berupa bilangan bulat yang valid.");
            }
        }
    }

    // Method bantu buat format angka ke tampilan Rupiah rapi pakai pemisah titik
    private static String formatRupiah(long nominal) {
        // Pakai simbol format Indonesia supaya ribuan dipisah pakai tanda titik
        DecimalFormatSymbols simbolIndonesia = new DecimalFormatSymbols(Locale.forLanguageTag("id-ID"));
        // Pola pemisah ribuan tanpa koma desimal buat nominal Rupiah bulat
        DecimalFormat pemformat = new DecimalFormat("#,##0", simbolIndonesia);
        // Gabungin awalan Rp sama angka terformat lalu kembalikan
        return "Rp" + pemformat.format(nominal);
    }
}
