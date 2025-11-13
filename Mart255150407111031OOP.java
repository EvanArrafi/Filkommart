import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Mart255150407111031OOP {

    public static void main(String[] args) {
        Locale.setDefault(Locale.forLanguageTag("id-ID"));
        Scanner input = new Scanner(System.in);
        
        Toko toko = new Toko();

        System.out.print("Masukkan nama kasir: ");
        String namaKasir = input.nextLine();

        Transaksi transaksi = new Transaksi(namaKasir);

        
        System.out.print("Masukkan jumlah jenis barang yang dibeli: ");
        int nBarang = input.nextInt();
        input.nextLine();

        for (int i = 0; i < nBarang; i++) {
            System.out.println("Data Barang ke-" + (i + 1));
            System.out.print("Nama Barang  : ");
            String namaBarang = input.nextLine();

            Barang barangDitemukan = toko.cariBarang(namaBarang);

            if (barangDitemukan != null) {
                System.out.print("Jumlah Pembelian  : ");
                int jumlah = input.nextInt();
                input.nextLine();

                ItemBelanja item = new ItemBelanja(barangDitemukan, jumlah);
                transaksi.tambahItem(item);

            } else {
                System.out.println(">> Maaf, barang '" + namaBarang + "' tidak ditemukan.");
            }
        }

        transaksi.hitungTotal();
        double totalBelanja = transaksi.getTotalBelanja();
        System.out.printf("Total Belanja Anda: Rp %,.0f%n", totalBelanja);

        double jumlahBayar = 0;
        while (jumlahBayar < totalBelanja) {
            System.out.print("Masukkan Jumlah Bayar: ");
            jumlahBayar = input.nextDouble();

            if (jumlahBayar < totalBelanja) {
                System.out.println("Jumlah uang yang dibayarkan kurang " + (int) (totalBelanja - jumlahBayar));
                System.out.println("Silahkan masukkan kembali sesuai atau diatas total belanja.");
            }
        }
        
        transaksi.setPembayaran(jumlahBayar);

        transaksi.cetakStruk();

        input.close();
    }
}

class Barang {
    private String nama;
    private double harga;

    public Barang(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }
}

class ItemBelanja {
    private Barang barang;
    private int jumlah;

    public ItemBelanja(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getTotalHarga() {
        return barang.getHarga() * jumlah;
    }
}

class Toko {
    private List<Barang> daftarBarang;

    public Toko() {
        daftarBarang = new ArrayList<>();
        daftarBarang.add(new Barang("Beras", 55000));
        daftarBarang.add(new Barang("Gula", 10000));
        daftarBarang.add(new Barang("Minyak Goreng", 56000));
        daftarBarang.add(new Barang("Sabun", 15000));
        daftarBarang.add(new Barang("Telur", 2500));
    }

    public Barang cariBarang(String nama) {
        for (Barang barang : daftarBarang) {
            if (barang.getNama().equalsIgnoreCase(nama)) {
                return barang;
            }
        }
        return null;
    }
}

class Transaksi {
    private static final DateTimeFormatter formatTanggal = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    private static final DateTimeFormatter formatWaktu = DateTimeFormatter.ofPattern("HH.mm");

    private String namaKasir;
    private LocalDateTime waktuTransaksi;
    private int receiptNumber;
    private int orderId;
    private List<ItemBelanja> items;
    
    private double subtotal;
    private double hargaDiskon;
    private int persenDiskon;
    private double totalBelanja;
    private double jumlahBayar;
    private double kembalian;

    public Transaksi(String namaKasir) {
        this.namaKasir = namaKasir;
        this.waktuTransaksi = LocalDateTime.now();
        this.items = new ArrayList<>();

        Random rand = new Random();
        this.receiptNumber = 10000 + rand.nextInt(100000);
        this.orderId = 100 + rand.nextInt(1000);

        this.subtotal = 0;
        this.hargaDiskon = 0;
        this.persenDiskon = 0;
        this.totalBelanja = 0;
    }

    public void tambahItem(ItemBelanja item) {
        items.add(item);
    }

    public void hitungTotal() {
        this.subtotal = 0;
        for (ItemBelanja item : items) {
            this.subtotal += item.getTotalHarga();
        }

        if (subtotal >= 500000) {
            persenDiskon = 20;
            hargaDiskon = (subtotal * 0.2);
        } else if (subtotal >= 100000) {
            persenDiskon = 10;
            hargaDiskon = (subtotal * 0.1);
        } else if (subtotal >= 50000) {
            persenDiskon = 5;
            hargaDiskon = (subtotal * 0.05);
        } else {
            persenDiskon = 0;
            hargaDiskon = 0;
        }

        this.totalBelanja = subtotal - hargaDiskon;
    }

    public void setPembayaran(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
        this.kembalian = jumlahBayar - totalBelanja;
    }

    public double getTotalBelanja() {
        return totalBelanja;
    }

    public void cetakStruk() {
        System.out.println("\n\n==================================================");
        System.out.printf("%35s %n", "Evan Arrafi Hermawan");
        System.out.printf("%33s %n", "255150407111031");
        System.out.printf("%-20s %28s%n", waktuTransaksi.format(formatTanggal), waktuTransaksi.format(formatWaktu));
        System.out.printf("%-20s %28s%n", "Receipt Number :", receiptNumber);
        System.out.printf("%-20s %28s%n", "Order ID       :", "MA" + orderId);
        System.out.printf("%-20s %28s%n", "Collected by   :", namaKasir);
        System.out.println("==================================================");

        for (ItemBelanja item : items) {
            System.out.printf("%s%n", item.getBarang().getNama());
            System.out.printf("  %dx\t @%,-15.0f\t %,10.0f%n",
                    item.getJumlah(),
                    item.getBarang().getHarga(),
                    item.getTotalHarga());
        }
        System.out.println("==================================================");
        
        System.out.printf("%-25s Rp %,20.0f%n", "Subtotal", subtotal);
        
        if (persenDiskon > 0) {
            String labelDiskon = "Diskon (" + persenDiskon + "%)";
            System.out.printf("%-25s-Rp %,20.0f%n", labelDiskon, hargaDiskon);
        }

        System.out.println("==================================================");
        System.out.printf("%-25s Rp %,20.0f%n", "Total", totalBelanja);
        System.out.printf("%-25s Rp %,20.0f%n", "Bayar", jumlahBayar);
        
        System.out.println("==================================================");
        System.out.printf("%-25s Rp %,20.0f%n", "Kembali", kembalian);
        
        System.out.printf("%40s %n", "Terimakasih Telah Berbelanja di");
        System.out.printf("%34s %n", "Evan Arrafi Hermawan");
    }
}
