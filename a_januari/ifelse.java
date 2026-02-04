package a_januari;
import java.util.Scanner;
public class ifelse {
  public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);

    System.out.println("masukkan nama");
    String nama = scanner.nextLine();
    System.out.println("masukkan umur");
    int umur = scanner.nextInt();
    System.out.println("apakah anda memiliki penyakit jantung?");
    boolean penyakit = scanner.nextBoolean();

    if (umur>=12 && umur<=50&& penyakit==false) {
      System.out.println(nama +" "+ " boleh mengikuti event ini");
    }else if (umur >= 12 && umur <=50 && penyakit == true){
      System.out.println(nama + " " + "belum boleh mengikuti event ini karena memiliki penyakit jantung");
    }else if (umur<12){
      System.out.println(nama + " " + "belum boleh mengikuti event ini karena masih dibawah umur");
    }else{
      System.out.println(nama + " " +" tidak dapat mengikuti event karena melebihi batas usia yang ditentukan");
    }

    }

  }