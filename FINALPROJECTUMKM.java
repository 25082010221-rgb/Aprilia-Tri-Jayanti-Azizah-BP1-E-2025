package BP;
import java.util.Scanner;
public class FINALPROJECTUMKM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama kasir: ");
        String kasir = input.nextLine();
        System.out.print("Masukkan nama pelanggan: ");
        String pelanggan = input.nextLine();

        String[] namaPesanan = new String[50];
        int[] jumlahPesanan = new int[50];
        int[] subtotalPesanan = new int[50];
        int[] biayaBungkus = new int[50];
        int index = 0;

        int total = 0;
        int totalBungkus = 0;
        boolean lanjut = true;

        while (lanjut) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Makanan");
            System.out.println("2. Minuman");
            System.out.println("3. Selesai & Cetak Struk");
            System.out.print("Pilih kategori: ");
            int kategori = input.nextInt();

            switch (kategori) {
                case 1:
                    System.out.println("\n--- MENU MAKANAN ---");
                    System.out.println("1. Pangsit Mie Ayam Jakarta Original  (Rp14.000)");
                    System.out.println("2. Pangsit Mie Ayam Yamin Level (0–5) (Rp14.000)");
                    System.out.println("3. Pangsit Mie Ayam Jakarta + Pentol  (Rp19.000)");
                    System.out.println("4. Song Mie Ayam                      (Rp19.000)");
                    System.out.println("5. Pangsit Mie Ayam Jakarta Jumbo     (Rp19.000)");
                    System.out.println("6. Pangsit Mie Ayam Yamin + Pentol    (Rp19.000)");
                    System.out.println("7. Pangsit Mie Ayam Yamin + Jamur     (Rp19.000)");
                    System.out.println("8. Pangsit Mie Ayam Yamin Jumbo       (Rp19.000)");
                    System.out.print("Pilih menu: ");
                    int menuMakan = input.nextInt();

                    String namaMakan = "";
                    int hargaMakan = 0;

                    switch (menuMakan) {
                        case 1: namaMakan = "Pangsit Mie Ayam Jakarta Original"; hargaMakan = 14000; break;
                        case 2: namaMakan = "Pangsit Mie Ayam Yamin"; hargaMakan = 14000; break;
                        case 3: namaMakan = "Pangsit Mie Ayam Jakarta + Pentol"; hargaMakan = 19000; break;
                        case 4: namaMakan = "Song Mie Ayam"; hargaMakan = 19000; break;
                        case 5: namaMakan = "Pangsit Mie Ayam Jakarta Jumbo"; hargaMakan = 19000; break;
                        case 6: namaMakan = "Pangsit Mie Ayam Yamin + Pentol"; hargaMakan = 19000; break;
                        case 7: namaMakan = "Pangsit Mie Ayam Yamin + Jamur"; hargaMakan = 19000; break;
                        case 8: namaMakan = "Pangsit Mie Ayam Yamin Jumbo"; hargaMakan = 19000; break;
                        default:
                            System.out.println("Menu tidak valid!");
                            continue;
                    }

                    if (menuMakan == 2) {
                        System.out.print("Masukkan level pedas (0–5): ");
                        int level = input.nextInt();
                        namaMakan += " Lv." + level;
                    }

                    System.out.print("Jumlah porsi: ");
                    int jumlahMakan = input.nextInt();

                    System.out.print("Apakah ingin dibungkus? (y/n): ");
                    char bungkus = input.next().charAt(0);
                    int biaya = 0;
                    if (bungkus == 'y' || bungkus == 'Y') {
                        biaya = 1000 * jumlahMakan;
                        totalBungkus += biaya;
                    }

                    int subtotal = (hargaMakan * jumlahMakan) + biaya;

                    namaPesanan[index] = namaMakan;
                    jumlahPesanan[index] = jumlahMakan;
                    subtotalPesanan[index] = subtotal;
                    biayaBungkus[index] = biaya;
                    index++;

                    total += subtotal;
                    System.out.println("Pesanan berhasil ditambahkan!");
                    break;

                case 2:
                    System.out.println("\n--- MENU MINUMAN ---");
                    System.out.println("1. Es Teh Manis             (Rp5.000)");
                    System.out.println("2. Es Jeruk Peras (Asli)    (Rp5.000)");
                    System.out.println("3. Es Hemaviton             (Rp5.000)");
                    System.out.println("4. Es Extrajoss             (Rp5.000)");
                    System.out.println("5. Es Milo                  (Rp5.000)");
                    System.out.println("6. Es Hilo                  (Rp5.000)");
                    System.out.println("7. Good Day FREEZE          (Rp5.000)");
                    System.out.println("8. Good Day Mochacino       (Rp5.000)");
                    System.out.println("9. Segar Sari Susu Soda     (Rp5.000)");
                    System.out.println("10. Pop Ice All Varian      (Rp5.000)");
                    System.out.println("11. Nutrisari All Varian    (Rp5.000)");
                    System.out.print("Pilih menu: ");
                    int menuMinum = input.nextInt();

                    String namaMinum = "";
                    int hargaMinum = 5000;
                    switch (menuMinum) {
                        case 1: namaMinum = "Es Teh Manis"; break;
                        case 2: namaMinum = "Es Jeruk Peras (Asli)"; break;
                        case 3: namaMinum = "Es Hemaviton"; break;
                        case 4: namaMinum = "Es Extrajoss"; break;
                        case 5: namaMinum = "Es Milo"; break;
                        case 6: namaMinum = "Es Hilo"; break;
                        case 7: namaMinum = "Good Day FREEZE"; break;
                        case 8: namaMinum = "Good Day Mochacino"; break;
                        case 9: namaMinum = "Segar Sari Susu Soda"; break;
                        case 10: namaMinum = "Pop Ice All Varian"; break;
                        case 11: namaMinum = "Nutrisari All Varian"; break;
                        default:
                            System.out.println("Menu tidak valid!");
                            continue;
                    }

                    System.out.print("Jumlah gelas: ");
                    int jumlahMinum = input.nextInt();
                    int subtotalMinum = hargaMinum * jumlahMinum;

                    namaPesanan[index] = namaMinum;
                    jumlahPesanan[index] = jumlahMinum;
                    subtotalPesanan[index] = subtotalMinum;
                    biayaBungkus[index] = 0; // minuman gak ada biaya bungkus
                    index++;

                    total += subtotalMinum;
                    System.out.println("Pesanan berhasil ditambahkan!");
                    break;

                case 3:
                    lanjut = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        // === STRUK PEMBELIAN ===
        System.out.println("\n==================================");
        System.out.println("           STRUK PEMBELIAN");
        System.out.println("==================================");
        System.out.println("Kasir     : " + kasir);
        System.out.println("Pelanggan : " + pelanggan);
        System.out.println("----------------------------------");

        for (int i = 0; i < index; i++) {
            System.out.println((i + 1) + ". " + namaPesanan[i]);
            System.out.println("   Jumlah : " + jumlahPesanan[i]);
            if (biayaBungkus[i] > 0)
                System.out.println("   Biaya Bungkus : Rp " + biayaBungkus[i]);
            System.out.println("   Subtotal : Rp " + subtotalPesanan[i]);
            System.out.println("----------------------------------");
        }

        System.out.println("Total Biaya Bungkus : Rp " + totalBungkus);
        System.out.println("TOTAL BAYAR         : Rp " + total);
        System.out.println("----------------------------------");

        int bayar;
        do {
            System.out.print("Masukkan uang bayar: Rp ");
            bayar = input.nextInt();
            if (bayar < total)
                System.out.println("⚠️  Uang tidak cukup!");
        } while (bayar < total);

        int kembalian = bayar - total;
        System.out.println("KEMBALIAN           : Rp " + kembalian);
        System.out.println("==================================");
        System.out.println("   Terima kasih telah berbelanja!");
        System.out.println("==================================");
    }
}
    

