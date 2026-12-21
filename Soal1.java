// Import DecimalFormat biar angka uang bisa diformat ke Rupiah yang rapi
import java.text.DecimalFormat;
// Import DecimalFormatSymbols supaya pemisah ribuannya pakai titik ala Indonesia
import java.text.DecimalFormatSymbols;
// Import Locale biar setting wilayah Indonesia rapi dan bebas warning deprecated
import java.util.Locale;
// Import Scanner buat baca input pesanan dan transaksi dari keyboard user
import java.util.Scanner;

// Class utama Soal1 buat program kasir sederhana Warung Kopi Bu Sari
public class Soal1 {

    // Harga kopi ditaruh di konstanta biar gampang diubah kalau sewaktu-waktu harganya naik
    private static final int HARGA_KOPI = 5000;
    // Harga teh juga disimpan di konstanta supaya nggak pakai angka mentah di tengah kode
    private static final int HARGA_TEH = 3000;
    // Batas minimal belanja buat nentuin pembeli udah berhak dapat diskon atau belum
    private static final long MINIMAL_BELANJA_DISKON = 50000L;
    // Besar persen diskonnya disimpan di sini biar aturan promonya terpusat di satu tempat
    private static final int PERSEN_DISKON = 10;

    // Method main sebagai titik awal jalan program kasir Warung Kopi Bu Sari
    public static void main(String[] args) {
        // Siapkan Scanner buat nerima ketikan input dari pengguna
        Scanner scanner = new Scanner(System.in);
        // Penanda loop supaya kasir bisa melayani lebih dari satu transaksi dalam sekali jalan
        boolean lanjutTransaksi = true;
        // Hitung berapa transaksi valid yang udah masuk buat laporan rekap di akhir
        int totalTransaksi = 0;
        // Kumpulin total gelas kopi yang laku selama sesi kasir berjalan
        int totalKopiTerjual = 0;
        // Kumpulin total gelas teh yang laku selama sesi kasir berjalan
        int totalTehTerjual = 0;
        // Kumpulin total diskon yang udah dikasih ke pembeli selama sesi ini
        long totalDiskonDiberikan = 0L;
        // Kumpulin total uang bersih yang masuk ke warung dari semua transaksi
        long totalPendapatanBersih = 0L;

        // Tampilkan header dan daftar harga di awal biar pembeli tahu harganya dulu
        cetakHeaderMenu();

        // Ulangi terus proses kasir selama user masih mau masukin transaksi baru
        while (lanjutTransaksi) {
            // Kasih label nomor transaksi biar urutannya jelas dan gampang dicek
            System.out.println("\n--- Transaksi #" + (totalTransaksi + 1) + " ---");

            // Minta jumlah kopi yang dibeli, minimal 0 supaya nggak bisa masukin angka minus
            int jumlahKopi = bacaBilanganBulat(scanner, "Jumlah kopi : ", 0);
            // Kalau input tiba-tiba habis, langsung berhenti aja biar program nggak crash
            if (jumlahKopi == -1) {
                // Keluar dari loop karena udah nggak ada input lagi yang bisa dibaca
                break;
            }

            // Minta jumlah teh yang dibeli dengan validasi minimal 0
            int jumlahTeh = bacaBilanganBulat(scanner, "Jumlah teh  : ", 0);
            // Stop dengan aman kalau input terputus pas habis isi jumlah kopi
            if (jumlahTeh == -1) {
                // Keluar dari loop supaya program langsung beres-beres dan tutup
                break;
            }

            // Subtotal kopi dari jumlah gelas dikali harga satuan, pakai long biar aman kalau jumlahnya gede
            long subtotalKopi = (long) jumlahKopi * HARGA_KOPI;
            // Subtotal teh dari jumlah gelas dikali harga satuan buat ditampilkan di struk
            long subtotalTeh = (long) jumlahTeh * HARGA_TEH;
            // Gabungin subtotal kopi dan teh buat dapetin total harga sebelum diskon
            long totalHarga = subtotalKopi + subtotalTeh;

            // Siapkan variabel diskon yang nanti diisi sesuai syarat minimal belanja
            long diskon;
            // Cek apakah total belanja udah minimal Rp50.000 buat dapetin diskon 10%
            if (totalHarga >= MINIMAL_BELANJA_DISKON) {
                // Hitung diskon 10% pakai bilangan bulat biar hasilnya pas tanpa koma
                diskon = totalHarga * PERSEN_DISKON / 100;
            }
            // Kalau total belanjanya masih di bawah Rp50.000, pembeli belum dapat diskon
            else {
                // Set diskon jadi 0 karena syarat minimal belanja belum terpenuhi
                diskon = 0L;
            }

            // Total yang harus dibayar itu total harga awal dikurangi potongan diskon
            long totalBayar = totalHarga - diskon;

            // Cetak struk belanja biar pembeli langsung lihat rincian harga, diskon, dan total bayar
            cetakStrukBelanja(totalTransaksi + 1, jumlahKopi, jumlahTeh, subtotalKopi, subtotalTeh, totalHarga, diskon, totalBayar);

            // Cuma transaksi yang ada belanjanya aja yang dimasukin ke omzet dan proses bayar
            if (totalHarga > 0) {
                // Tambah hitungan transaksi valid buat rekap akhir
                totalTransaksi++;
                // Tambahkan jumlah kopi transaksi ini ke total kopi terjual
                totalKopiTerjual += jumlahKopi;
                // Tambahkan jumlah teh transaksi ini ke total teh terjual
                totalTehTerjual += jumlahTeh;
                // Tambahkan potongan transaksi ini ke total diskon harian
                totalDiskonDiberikan += diskon;
                // Tambahkan total bayar transaksi ini ke omzet bersih warung
                totalPendapatanBersih += totalBayar;
                // Kasih opsi input uang tunai biar kasir bisa langsung hitung kembaliannya
                prosesPembayaranTunai(scanner, totalBayar);
            }
            // Kalau pembeli masukin 0 kopi dan 0 teh, kasih info aja tanpa hitung bayar
            else {
                // Kasih tahu user kalau transaksi kosong nggak perlu dibayar dan nggak masuk omzet
                System.out.println("Info: Tidak ada minuman yang dipesan pada transaksi ini.");
            }

            // Tanya ke kasir apakah mau lanjut transaksi berikutnya atau udah selesai
            lanjutTransaksi = tanyaTransaksiBaru(scanner);
        }

        // Tampilkan rekap penjualan harian kalau minimal ada satu transaksi yang jadi
        if (totalTransaksi > 0) {
            // Cetak ringkasan jumlah transaksi, minuman terjual, diskon, dan total omzet
            cetakRekapHarian(totalTransaksi, totalKopiTerjual, totalTehTerjual, totalDiskonDiberikan, totalPendapatanBersih);
        }

        // Ucapan penutup santai sebelum program selesai dijalankan
        System.out.println("\nTerima kasih telah menggunakan kasir Warung Kopi Bu Sari.");
        // Tutup Scanner kalau udah selesai dipakai biar resource nggak kebuang
        scanner.close();
    }

    // Method buat nampilin judul dan daftar harga di awal biar tampilannya langsung rapi
    private static void cetakHeaderMenu() {
        // Garis atas buat bingkai judul kasir
        System.out.println("================================================");
        // Judul program kasir Warung Kopi Bu Sari
        System.out.println("        KASIR WARUNG KOPI BU SARI               ");
        // Garis pemisah antara judul dan daftar harga
        System.out.println("================================================");
        // Tampilkan harga kopi per gelas dalam format Rupiah biar enak dibaca
        System.out.println(" 1. Kopi  : " + formatRupiah(HARGA_KOPI) + " / gelas");
        // Tampilkan harga teh per gelas dalam format Rupiah
        System.out.println(" 2. Teh   : " + formatRupiah(HARGA_TEH) + " / gelas");
        // Garis tipis buat misahin daftar menu sama info promo
        System.out.println("------------------------------------------------");
        // Kasih tahu info diskon biar pembeli tahu batas minimal buat dapat potongan
        System.out.println(" Promo: Diskon " + PERSEN_DISKON + "% untuk belanja min. " + formatRupiah(MINIMAL_BELANJA_DISKON));
        // Garis penutup header menu
        System.out.println("================================================");
    }

    // Method buat nyetak struk belanja supaya rinciannya rapi dan gampang dicek
    private static void cetakStrukBelanja(int nomorTransaksi, int jumlahKopi, int jumlahTeh, long subtotalKopi, long subtotalTeh, long totalHarga, long diskon, long totalBayar) {
        // Garis pembatas atas buat misahin area input sama hasil struk
        System.out.println("\n================================================");
        // Judul struk plus nomor urut transaksinya
        System.out.println("           STRUK BELANJA #" + nomorTransaksi);
        // Garis pemisah di bawah judul struk
        System.out.println("================================================");
        // Tampilkan jumlah kopi sesuai contoh soal plus rincian perkaliannya biar makin jelas
        System.out.println("Jumlah kopi : " + jumlahKopi + " (" + jumlahKopi + " x " + formatRupiah(HARGA_KOPI) + " = " + formatRupiah(subtotalKopi) + ")");
        // Tampilkan jumlah teh sesuai contoh soal plus rincian perkaliannya
        System.out.println("Jumlah teh  : " + jumlahTeh + " (" + jumlahTeh + " x " + formatRupiah(HARGA_TEH) + " = " + formatRupiah(subtotalTeh) + ")");
        // Garis pemisah antara rincian pesanan sama bagian total bayar
        System.out.println("------------------------------------------------");
        // Tampilkan total harga kotor sebelum kena potongan
        System.out.println("Total harga : " + formatRupiah(totalHarga));

        // Cek apakah ada diskon biar teks persenannya cuma muncul pas memang dapat diskon
        if (diskon > 0) {
            // Tampilkan nominal diskon beserta label 10% biar pembeli tahu besar potongannya
            System.out.println("Diskon      : " + formatRupiah(diskon) + " (" + PERSEN_DISKON + "%)");
        }
        // Kalau nggak dapat diskon, cukup tampilkan Rp0 aja
        else {
            // Tampilkan diskon Rp0 sesuai kondisi belanja di bawah minimal
            System.out.println("Diskon      : " + formatRupiah(diskon));
        }

        // Tampilkan total akhir yang harus dibayar pembeli setelah dipotong diskon
        System.out.println("Total bayar : " + formatRupiah(totalBayar));
        // Garis penutup bawah struk
        System.out.println("================================================");

        // Kalau udah belanja tapi belum nyampe Rp50.000, kasih info kurang berapa lagi buat dapat diskon
        if (totalHarga > 0 && totalHarga < MINIMAL_BELANJA_DISKON) {
            // Hitung selisih dari batas minimal promo biar pembeli tahu kurangnya berapa
            long sisaUntukDiskon = MINIMAL_BELANJA_DISKON - totalHarga;
            // Tampilkan tips promo biar pengalaman kasirnya makin terasa nyata
            System.out.println("Tips Promo  : Tambah belanja " + formatRupiah(sisaUntukDiskon) + " lagi untuk diskon " + PERSEN_DISKON + "%!");
        }
    }

    // Method buat hitung pembayaran tunai dan kembalian dengan validasi uang kurang
    private static void prosesPembayaranTunai(Scanner scanner, long totalBayar) {
        // Ulang terus sampai pembeli masukin uang yang cukup atau pilih lewati pakai 0
        while (true) {
            // Minta nominal uang bayar, kalau masukin 0 berarti langsung skip hitung kembalian
            long uangBayar = bacaBilanganPanjang(scanner, "Uang bayar (0 untuk lewati): Rp", 0L);
            // Langsung keluar dari method kalau input habis atau user milih lewati
            if (uangBayar == -1L || uangBayar == 0L) {
                // Nggak perlu hitung kembalian lagi jadi langsung balik ke pemanggil
                return;
            }
            // Cek apakah uang yang dikasih pembeli udah cukup buat nutup total bayar
            if (uangBayar >= totalBayar) {
                // Kembalian didapat dari uang pembeli dikurangi total tagihan
                long kembalian = uangBayar - totalBayar;
                // Tampilkan nominal uang tunai yang diterima kasir
                System.out.println("Uang diterima : " + formatRupiah(uangBayar));
                // Tampilkan uang kembalian yang perlu dikasih ke pembeli
                System.out.println("Kembalian     : " + formatRupiah(kembalian));
                // Keluar dari method karena pembayaran udah beres
                return;
            }
            // Kalau uangnya masih kurang, kasih tahu kurangnya berapa lalu minta input lagi
            else {
                // Hitung sisa kekurangan uang supaya pembeli langsung tahu kurangnya berapa
                long kurangBayar = totalBayar - uangBayar;
                // Tampilkan pesan error yang jelas biar user masukin nominal ulang
                System.out.println("Error: Uang bayar kurang " + formatRupiah(kurangBayar) + ". Silakan masukkan ulang.");
            }
        }
    }

    // Method buat nanya user mau lanjut ke transaksi baru atau cukup sampai sini
    private static boolean tanyaTransaksiBaru(Scanner scanner) {
        // Loop terus sampai user kasih jawaban yang bener yaitu y atau n
        while (true) {
            // Tampilkan pertanyaan konfirmasi di baris yang sama biar rapi
            System.out.print("\nLayani transaksi berikutnya? (y/n) : ");
            // Cek dulu masih ada baris input atau nggak biar aman dari error EOF
            if (!scanner.hasNextLine()) {
                // Balikin false biar program langsung nutup dengan rapi kalau input habis
                return false;
            }
            // Baca jawaban user lalu rapikan spasi dan ubah ke huruf kecil biar gampang dicek
            String pilihan = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
            // Kalau user jawab y atau ya, lanjut ke transaksi berikutnya
            if (pilihan.equals("y") || pilihan.equals("ya")) {
                // Balikin true supaya loop kasir jalan lagi
                return true;
            }
            // Kalau user jawab n atau tidak, akhiri sesi kasir
            else if (pilihan.equals("n") || pilihan.equals("tidak")) {
                // Balikin false biar keluar dari loop lalu tampilkan rekap harian
                return false;
            }
            // Kalau jawabannya melenceng dari y/n, minta user ketik ulang
            else {
                // Kasih tahu pilihan yang diterima biar user nggak bingung
                System.out.println("Error: Masukkan 'y' untuk ya atau 'n' untuk tidak.");
            }
        }
    }

    // Method buat nampilin ringkasan penjualan harian pas kasir selesai dipakai
    private static void cetakRekapHarian(int totalTransaksi, int totalKopi, int totalTeh, long totalDiskon, long totalOmzet) {
        // Garis pembatas atas laporan rekap
        System.out.println("\n================================================");
        // Judul rekap penjualan warung
        System.out.println("       REKAP PENJUALAN WARUNG BU SARI           ");
        // Garis pemisah bawah judul rekap
        System.out.println("================================================");
        // Tampilkan berapa total transaksi yang berhasil masuk
        System.out.println("Total transaksi : " + totalTransaksi);
        // Tampilkan total gelas kopi yang laku terjual
        System.out.println("Total kopi      : " + totalKopi + " gelas");
        // Tampilkan total gelas teh yang laku terjual
        System.out.println("Total teh       : " + totalTeh + " gelas");
        // Tampilkan total diskon yang udah dikasih sepanjang sesi
        System.out.println("Total diskon    : " + formatRupiah(totalDiskon));
        // Tampilkan total pendapatan bersih warung dalam format Rupiah
        System.out.println("Total omzet     : " + formatRupiah(totalOmzet));
        // Garis penutup bawah rekap
        System.out.println("================================================");
    }

    // Method bantu buat baca angka int yang udah divalidasi biar program nggak crash kalau salah ketik
    private static int bacaBilanganBulat(Scanner scanner, String prompt, int batasMinimal) {
        // Ulang terus sampai user masukin angka bulat yang bener dan sesuai batas minimal
        while (true) {
            // Cetak label input tanpa pindah baris biar kursornya sejajar
            System.out.print(prompt);
            // Cek dulu masih ada input atau nggak biar nggak error kalau input berakhir
            if (!scanner.hasNextLine()) {
                // Balikin -1 sebagai tanda input udah habis
                return -1;
            }
            // Ambil input satu baris lalu buang spasi di kiri-kanan biar parsing-nya bersih
            String teksInput = scanner.nextLine().trim();
            // Coba ubah teks ke int, sekalian jaga-jaga kalau user salah ketik huruf
            try {
                // Konversi teks input jadi bilangan bulat buat dipakai ngitung
                int nilai = Integer.parseInt(teksInput);
                // Cek apakah angkanya lebih kecil dari batas minimal yang dibolehin
                if (nilai < batasMinimal) {
                    // Kasih tahu user kalau angkanya nggak boleh di bawah batas minimal
                    System.out.println("Error: Nilai tidak boleh kurang dari " + batasMinimal + ".");
                }
                // Kalau udah lolos validasi, langsung kembalikan nilainya
                else {
                    // Balikin angka yang udah aman ke method yang manggil
                    return nilai;
                }
            }
            // Tangkap error kalau user malah ketik huruf, simbol, atau kosong
            catch (NumberFormatException e) {
                // Ingatkan user buat isi angka bulat aja tanpa bikin program langsung mati
                System.out.println("Error: Input harus berupa bilangan bulat (contoh: 0, 4, 8).");
            }
        }
    }

    // Method bantu buat baca nominal uang tipe long biar aman kalau nominal pembayarannya besar
    private static long bacaBilanganPanjang(Scanner scanner, String prompt, long batasMinimal) {
        // Ulang terus sampai nominal uang yang dimasukin valid
        while (true) {
            // Tampilkan prompt input uang bayar di baris yang sama
            System.out.print(prompt);
            // Cek ketersediaan baris input biar aman dari EOF
            if (!scanner.hasNextLine()) {
                // Balikin -1 sebagai tanda nggak ada input pembayaran
                return -1L;
            }
            // Ambil input lalu hapus titik pemisah ribuan biar user bebas ketik 50000 atau 50.000
            String teksBersih = scanner.nextLine().trim().replace(".", "");
            // Coba ubah string nominal jadi long sambil jaga-jaga dari karakter aneh
            try {
                // Konversi teks nominal jadi angka long buat dibandingin sama total bayar
                long nilai = Long.parseLong(teksBersih);
                // Pastikan nominalnya nggak minus atau di bawah batas minimal
                if (nilai < batasMinimal) {
                    // Kasih pesan error kalau user masukin nominal negatif
                    System.out.println("Error: Nominal tidak boleh kurang dari " + batasMinimal + ".");
                }
                // Kalau nominal udah valid, langsung kembalikan hasilnya
                else {
                    // Balikin nominal uang yang udah lolos pengecekan
                    return nilai;
                }
            }
            // Tangkap error kalau inputnya bukan angka yang valid
            catch (NumberFormatException e) {
                // Minta user masukin ulang nominal berupa angka aja
                System.out.println("Error: Nominal harus berupa angka valid (contoh: 50000).");
            }
        }
    }

    // Method bantu buat ubah angka biasa jadi format Rupiah kayak Rp52.000 biar rapi
    private static String formatRupiah(long nominal) {
        // Pakai simbol format Indonesia supaya pemisah ribuannya pakai tanda titik
        DecimalFormatSymbols simbolIndonesia = new DecimalFormatSymbols(Locale.forLanguageTag("id-ID"));
        // Atur pola ribuan tanpa koma desimal karena transaksi warung pakai angka bulat
        DecimalFormat pemformat = new DecimalFormat("#,##0", simbolIndonesia);
        // Gabungin awalan Rp dengan angka yang udah diformat lalu kembalikan
        return "Rp" + pemformat.format(nominal);
    }
}
