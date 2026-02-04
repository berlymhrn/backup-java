package dasar;
class Mahasiswa {   //parents class
  private String nama; // deklarasi atribut 

  public Mahasiswa(String nama) { //membuat konstruktor dengan parameter nama
     this.nama = nama; 
  }
  public String getNama() { // method getter untuk mengambil nilai variabel nama
     return nama;
  }
  public void cetakNama() { // ini method untuk mencetak nama mahasiswa
     System.out.println("Nama Mahasiswa: " + nama);
  }
}
class MahasiswaBaru extends Mahasiswa { // child class
  private String nama; 
  public MahasiswaBaru(String nama) { // konstruktor dengan parameter nama
     super(nama); // memanggil konstruktor dari kelas induk
     this.nama = nama; 
  }
  @Override 
  public void cetakNama() { // method untuk mencetak nama mahasiswa baru
     System.out.println("Nama Mahasiswa Baru: " + nama);
  }
}
public class polimofisme { 
  public static void main(String[] args) { 
     Mahasiswa mahasiswa1 = new Mahasiswa("Ucup"); // membuat objek dari parents class
     Mahasiswa mahasiswa2 = new MahasiswaBaru("Budi"); // membuat objek dari child class

     mahasiswa1.cetakNama(); // memanggil method pada objek mahasiswa1
     mahasiswa2.cetakNama(); // memanggil method pada objek mahasiswa2
  }
}
