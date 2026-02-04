package b_februari;
import java.util.Scanner;
public class gajiArray2 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
   

    System.out.println("Masukkan jumlah karyawan");
    int x = scanner.nextInt();
    
    char golongan [] = new char [x];
    double gajiPokok[] = new double [x];
    boolean anak [] = new boolean [x];
    int jumlahAnak [] = new int [x];
    double gajiBersih [] = new double [x];
    double tunjanganPasangan [] = new double [x];
    double tunjanganAnak [] = new double [x];
    boolean menikah [] = new boolean [x];
    String nama [] = new String [x];

    scanner.nextLine();

    for (int i=0;i<x;i++){
      System.out.println("karyawan ke =  "+(i+1));

      System.out.print("Nama : ");
      nama[i]=scanner.next();

      System.out.println("Gaji golongan A = Rp 1.000.000");
      System.out.println("Gaji golongan B = Rp  750.000");
      System.out.println("Gaji golongan C = Rp  500.000");
      System.out.println("masukkan golongan anda A/B/C");
      golongan[i]= scanner.next(). charAt(0);

      switch (golongan[i]) {
        case 'A':
          gajiPokok[i] = 1000000;
          break;
        case 'B':
          gajiPokok[i] = 750000;
          break;
        case 'C':
          gajiPokok[i] = 500000;
          break;
        default:
        System.out.println("gaji yang dimasukkan salah ");
        System.exit(0);
          break;
      }
      System.out.println("apakah anda sudah menikah?");
      menikah [i] = scanner.nextBoolean();
      if (menikah[i]==true){
        tunjanganPasangan[i] = gajiPokok[i]*0.10;

        System.out.println("apakah anda memiliki anak?");
        anak[i] = scanner.nextBoolean();
        if (anak[i]==true){
          System.out.println("masukkan jumlah anak");
          jumlahAnak[i] = scanner.nextInt();
          if(jumlahAnak[i]<=2){
            tunjanganAnak [i]= 0.05*jumlahAnak[i]*gajiPokok[i];
          }else if(jumlahAnak[i]>2){
            tunjanganAnak[i] = 0.05*2*gajiPokok[i];
      }
        }
      gajiBersih[i]=gajiPokok[i]+tunjanganPasangan[i]+tunjanganAnak[i];
    }
  }
    System.out.println(" ");
    System.out.println("DAFTAR  GAJI KARYAWAN");
    System.out.println("=======================================================================================================================================================");
    System.out.println("No         Nama              Golongan               Gaji Pokok        Tunjangan Menikah    Jumlah Anak         Tunjangan Anak       Gaji Bersih  ");
    System.out.println("=======================================================================================================================================================");

    for (int i=0; i<x;i++) {
      System.out.println((i+1)+"         "+nama[i]+"                   "+golongan[i]+"                    "+gajiPokok[i]+"             "+tunjanganPasangan[i] + "             "+jumlahAnak[i]+ "                 "+tunjanganAnak[i] + "             " + gajiBersih[i]);
}
}
}
