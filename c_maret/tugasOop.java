package c_maret;
import java.util.Scanner;
class bangunRuang{    //membuat class untuk objek
  int panjang;        // membuat atribut atau mendeklaasikan variable
  int lebar;
  int tinggi;

  public int kelilingBalok(){   //method untuk rumus keliling balok
    int keliling = 4*(panjang+lebar+tinggi);
    return keliling;
  }
  public int luasBalok() {      // method untuk rumus luas balok
    int luas = 2*((panjang*lebar)+(panjang*tinggi)+(lebar*tinggi));
    return luas;
  }
  public int volumeBalok(){     //method untuk rumus volume balok
    int volume = panjang*lebar*tinggi;
    return volume;
  }
}
public class tugasOop{
  public static void main(String[] args) {    //method utama 
    Scanner scanner = new Scanner (System.in);

    bangunRuang balok = new bangunRuang();
    System.out.println("masukkan panjang");     
    balok.panjang = scanner.nextInt();        //mengisi atribut yg dibuat pada class
    System.out.println("masukkan lebar");
    balok.lebar = scanner.nextInt();          //mengisi atribut yg dibuat pada class
    System.out.println("masukkan tinggi");
    balok.tinggi = scanner.nextInt();         //mengisi atribut yg dibuat pada class

    int keliling = balok.kelilingBalok();     //memanggil method  yg tadi dibuat
    System.out.println("keliling balok = "+ keliling);
    int luas = balok.luasBalok();            
    System.out.println("luas balok = " + luas );
    int volume = balok.volumeBalok();
    System.out.println("volume balok = " + volume);
  }
}