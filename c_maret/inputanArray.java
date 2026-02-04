package c_maret;

import java.util.Scanner;
public class inputanArray{
  public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);

    int negara,kota;

    System.out.println("Jumlah Negara Yang Ingin Dimasukkan");
    negara= scanner.nextInt();
    System.out.println("Jumlah Kota Yang Ingin Dimasukkan");
    kota=scanner.nextInt();
    kota+=1;

    String [][] masukkan = new String [negara][kota];
    for(int x=0;x<masukkan.length;x++){
      System.out.println("masukkan nama negara ke "+(x+1));
      masukkan[x][0] = scanner.next();
      for(int y=1;y<masukkan[x].length;y++){
        System.out.printf("masukkan nama kota ke %s dari negara %s ",y,x+1);
        masukkan[x][y] = scanner.next();
      }
    }
    System.out.println("===========================");
    for(int x=0;x<masukkan.length;x++){
      System.out.printf("negara ke %s : %s\n",x+1,masukkan[x][0]);
      for(int y=1;y<masukkan[x].length;y++){
        System.out.printf("%s merupakan kota dari negara %s \n",masukkan[x][y],masukkan[x][0]);
      }
    }
}
}