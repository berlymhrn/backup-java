import java.util.Scanner;
public class coba{
  public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);

    System.out.println("masukkan angka");
    int angka = scanner.nextInt();
    int hasil = angka%2;
    if(hasil==0){
      System.out.println(angka + " merupakan bilangan genap");
    }else{
      System.out.println(angka + " merupakan bilangan ganjil");
    }
  }
}