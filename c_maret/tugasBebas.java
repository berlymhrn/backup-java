package c_maret;
import java.util.Scanner;
import java.text.DecimalFormat;
public class tugasBebas {
  public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);
    DecimalFormat format = new DecimalFormat("0.#");

    //daftar harga
    System.out.println("==========================================");
    System.out.println("DAFTAR HARGA ABCD ELECTRONIC ONLINE MART ");
    System.out.println("==========================================");
    System.out.println("1. Kipas Angin Portable Mini = Rp 50.000");
    System.out.println("2. Smart Lamp  = Rp 65.000");
    System.out.println("3. Powerbank 10.000 mAh = Rp 100.000");
    System.out.println("4. Headset = Rp 60.000");
    System.out.println("5. Wireless Mouse = Rp 80.000");
    System.out.println("==========================================");

    System.out.print("Berapa item yang ingin anda beli?\n> ");
    int x= scanner.nextInt();

    int [] kode = new int [x];
    int []jumlah = new int [x];
    String [] namaBarang = new String[x];
    double [] harga = new double[x];
    double []berat = new double[x];
    double totalHarga=0 ;
    int  pengiriman = 0;
    String pulau = " ";
    double ongkir = 0;
    double totalOngkir =0;
    double totalBerat;
    double pembayaran ;
    double diskon =0;
    double totalHarga2 =  0;
    double totalBerat2 = 0;

    //input barang

    for ( int y=0;y<x;y++){
      System.out.printf("Item ke-%d beli apa? (Masukkan kode angka)\n> ", y+1);
      kode[y]= scanner.nextInt();

        switch (kode[y]) {
          case 1:
            namaBarang[y]="Kipas Angin Portable Mini";
            harga[y]=50000;
            berat[y]=0.2;
            break;
          case 2:
            namaBarang[y]="Smart Lamp ";
            harga[y]=65000;
            berat[y]=0.1;
            break;
          case 3:
            namaBarang[y]="Powerbank 10.000 mAh";
            harga[y]=100000;
            berat[y]=0.4;
            break;
          case 4:
            namaBarang[y]="Headset";
            harga[y]=60000;
            berat[y]=0.3;
            break;
         case 5:
            namaBarang[y]="Wireless Mouse";
            harga[y]=80000;
            berat[y]=0.2;
            break;
          default:
          System.out.println("input yang anda masukkan salah");
          System.exit(0);
            break;
        }

        System.out.printf("Item ke-%d mau beli berapa?\n> ", y+1);
        jumlah[y] = scanner.nextInt();
    }

    //ongkir
    System.out.println("\n==========================================");
    System.out.println("PULAU UNTUK PENGIRIMAN BARANG");
    System.out.println("==========================================");
    System.out.println("1. Jawa");
    System.out.println("2. Bali");
    System.out.println("3. Nusa Tenggara");
    System.out.println("4. Sumatra");
    System.out.println("5. Kalimantan");
    System.out.println("6. Sulawesi");
    System.out.println("7. Maluku");
    System.out.println("8. Papua");
    
    System.out.print("Mau dikirim ke pulau mana? (Masukkan kode angka)\n> ");
    pengiriman = scanner.nextInt();
    switch (pengiriman) {
        case 1:
        pulau="Jawa";
        ongkir= 30000;
        break;

        case 2:
        pulau="Bali";
        ongkir= 40000;
        break;

        case 3:
        pulau="Nusa Tenggara";
        ongkir= 45000;
        break;

        case 4:
        pulau="Sumatra";
        ongkir= 65000;
        break;

        case 5:
        pulau="Kalimantan";
        ongkir= 75000;
        break;

        case 6:
        pulau="Sulawesi";
        ongkir= 90000;
        break;

        case 7:
        pulau="Maluku";
        ongkir= 110000;
        break;

        case 8:
        pulau="Papua";
        ongkir= 120000;
        break;
        default:
        System.out.println("Input yang anda masukkan salah");
        System.exit(0);
        break;
    }
//meghitung total harga dan diskon
  for(int y = 0; y <x; y++){
    totalHarga = harga[y] * jumlah[y];
    totalHarga2 += totalHarga;
    if(totalHarga2>=200000&&totalHarga2<500000){
      diskon=totalHarga2*0.10;
    }else if(totalHarga2>=500000){
      diskon=totalHarga2*0.25;
    }else{
      diskon=totalHarga2*0;
    }
  }

//menghitung ongkir. 
  for(int y = 0; y<x; y++){
    totalBerat = berat[y] * jumlah[y];
    totalBerat2 += totalBerat;
    if(totalBerat<=1){
      totalOngkir = ongkir;
    } else if(totalBerat>1) {
      totalOngkir = totalBerat2*ongkir;
    }
  }

  System.out.println("\n---------------------------------------------------------------");
  System.out.printf("%-4s | %-25s | %-10s | %-14s|\n", "NO", "NAMA BARANG", "HARGA", "JUMLAH BARANG");
  for(int y = 0; y<x; y++){
    System.out.printf("%-4d | %-25s | %-10s | %-14s|\n", y+1, namaBarang[y], "Rp "+format.format(harga[y]), jumlah[y]);
  }
  System.out.println("---------------------------------------------------------------");
  System.out.println("");
  System.out.println("Total Harga Barang = "+format.format(totalHarga2));
  System.out.println("Diskon = Rp " + format.format(diskon));
  System.out.println("Ongkir ke "+pulau+" = Rp "+ format.format(totalOngkir));
  pembayaran= totalHarga2-diskon+totalOngkir;
  System.out.println("Yang harus Anda bayar = Rp " +format.format(pembayaran));
  
}
}
