package b_februari;
import java.util.Scanner;
public class bilangan {
public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  int angka,angka1,x,y,z,i;
  int bilAwal=0;
  int bilAkhir=0;
  char ulang;

  do{
    System.out.println("masukkan bilangan awal");
    bilAwal = scanner.nextInt();
    System.out.println("masukkan bilangan akhir");
    bilAkhir = scanner.nextInt();

    System.out.println("bilangan genap= ");
    for(x = bilAwal;x<=bilAkhir;x++){
      if (x%2==0){
        System.out.println(x+" ,");
      }
    }
    System.out.println("bilangan ganjil= ");
    for(y=bilAwal;y<=bilAkhir;y++){
      if(y%2!=0){
        System.out.println(y+",");
      }
    }
    System.out.println("bilangan prima= ");
    for(z=bilAwal;z<=bilAkhir;z++){
      int bill=0;
      for(i=1;i<=z;i++){
        if(z%i==0){
          bill=bill+1;
        }
      }
      if (bill==2){
        System.out.println(z+",");
      }
    }
    System.out.println("mengulang lagi?(y/t)");
     ulang = scanner.next().charAt(0);

  }while(ulang=='y');
  
}
}