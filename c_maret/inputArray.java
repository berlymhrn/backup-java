package c_maret;
import java.util.Scanner;
public class inputArray{
  public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);

    int negara,kota;

    System.out.println("jumlah negara yang ingin dimasukkan");
    negara= scanner.nextInt();
    System.out.println("jumlah kota yang ingin dimasukkan");
    kota=scanner.nextInt();
    kota+=1;

    String [][] masukkan = new String [negara][kota];
    for(int x=0;x<masukkan.length;x++){
      System.out.println("masukkan nama negara ke "+(x+1));
      masukkan[x][0] = scanner.next();
      for(int y=1;y<masukkan[x].length;y++){
        System.out.println("masukkan nama kota ke "+y);
        masukkan[x][y] = scanner.next();
      }
    }
    System.out.println("===========================");
    for(int x=0;x<masukkan.length;x++){
      System.out.printf("negara ke %s : %s\n",x+1,masukkan[x][x]);
      for(int y=1;y<masukkan[x].length;y++){
        System.out.printf("kota ke %s : %s\n",y,masukkan[x][y]);
      }
    }
}
}