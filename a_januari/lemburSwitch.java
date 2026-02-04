package a_januari;

import java.util.Scanner;
public class lemburSwitch {
 public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int status,totalLembur,upahPokok;
    int upahLembur=0;
    int upahDiterima=0;

    System.out.println("masukkan nama anda");
    String nama = scanner.nextLine();

    System.out.println("1. karyawan tetap");
    System.out.println("2. karyawan kontrak");
    System.out.println("pilih status karyawan anda (isi dengan angka)");
    status = scanner.nextInt();
    switch (status) {
      case 1:
      upahPokok = 750000;
        break;
      case 2 :
      upahPokok = 500000;
        break;
      default:
      upahPokok = 0;
      System.exit(0);
        break;
    }

    System.out.println("berapa jam anda lembur?");
    totalLembur = scanner.nextInt();
    if(totalLembur<=10){
      upahLembur = 10000*totalLembur;

    } else if (totalLembur>=10 && totalLembur<=30){
      upahLembur =((totalLembur-10)*15000)+100000;
      
    }else if (totalLembur>=30){
      upahLembur = ((30-10)*15000)+(100000);
    }
    upahDiterima = upahPokok+upahLembur;
    System.out.println("upah yang anda terima yaitu " +upahDiterima);
    
    System.out.println(" ");
    System.out.println("===========================================");
    System.out.println("Nama Karyawan = " + nama);
    System.out.println("Status Karyawan (Tetap = 1 | Kontrak = 2) = " + status);
    System.out.println("Upah Pokok = " + upahPokok);
    System.out.println("Lama Lembur = " + totalLembur);
    System.out.println("Upah Lembur = " + upahLembur);
    System.out.println("Upah Yang Diterima = " + upahDiterima );

    }
  }
