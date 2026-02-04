package a_januari;
import java.util.Scanner;
public class gajiswitch {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
            int jumlahAnak;
            int gajiPokok = 0;
            boolean menikah;
            boolean anak;
            double tunjanganAnak=0;
            double tunjanganPasangan,gajiBersih;

            System.out.println("Gaji golongan A = Rp 1.000.000");
            System.out.println("Gaji golongan B = Rp  750.000");
            System.out.println("Gaji golongan C = Rp  500.000");
            System.out.println("masukkan golongan anda A/B/C");
            char golongan = scanner.next(). charAt(0);

            switch (golongan) {
              case 'A':
              gajiPokok = 1000000;
                break;
              case 'B':
              gajiPokok = 750000;
                break;
              case 'C':
              gajiPokok = 500000;
                break;
              default:
              gajiPokok = 0;
              System.exit(0);
                break;
            }
            
            System.out.println("apakah anda sudah menikah?");
             menikah = scanner.nextBoolean();

            if(menikah == true ){
              tunjanganPasangan = gajiPokok*0.10;
            System.out.println("apakah anda memiliki anak?");
             anak = scanner.nextBoolean();
                if(anak==true){
                    System.out.println("berapa jumlah anak yang anda miliki?");
                    jumlahAnak = scanner.nextInt();
                    if(jumlahAnak<=2){
                        tunjanganAnak = 0.05*jumlahAnak*gajiPokok;
                    }else if(jumlahAnak>2){
                        tunjanganAnak = 0.05*2*gajiPokok;
                    }
                }else {
                    tunjanganAnak=gajiPokok*0;
                }
            } else  {
              tunjanganPasangan=gajiPokok*0;
            }
            gajiBersih = gajiPokok + tunjanganPasangan +tunjanganAnak;
            System.out.println("gaji bersih yang anda terima yaitu " + gajiBersih);
          }
}
