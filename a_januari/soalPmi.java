package a_januari;
import java.util.Scanner;
public class soalPmi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in); {
          
            System.out.println("masukkan nama");
            String nama = scanner.nextLine();
            System.out.println("masukkan usia");
            int usia = scanner.nextInt();
            System.out.println("masukkan berat");
            int berat = scanner.nextInt();
            System.out.println("masukkan tinggi");
            double tinggi = scanner.nextInt();
            double tinggim = tinggi/100;
            double bmi = berat/(tinggim*tinggim);
            String status;
            
            if (usia >=17 && bmi >= 18 && bmi <= 24){
                status = "lolos";
                System.out.println( nama  +  status );
            }else {
                status = "tidak lolos";
                System.out.println(nama + status);


            }
        }
        
    }
    
}
