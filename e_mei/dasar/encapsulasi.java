package dasar;

public class Mahasiswa {
  private String nama; // deklarasi atribut
  
  public Mahasiswa() {    //membuat konstruktor tanpa parameter
      nama = "";
  }
  
  public Mahasiswa(String nama) { //membuat konstruktor dgn parameter
      this.nama = nama;
  }

  public String getNama() {  // method getter untuk mengambil nilai dari atribut nama
      return nama;
  }
  

  public void setNama(String nama) {  // method setter untuk mengubah nilai dari atribut nama
      this.nama = nama;
  }
  
  public static void main(String[] args) {
      Mahasiswa mahasiswa1 = new Mahasiswa("Ucup"); // membuat objek dgn mengisi parameter
      Mahasiswa mahasiswa2 = new Mahasiswa("Budi"); // membuat objek dgn mengisi parameter 
      System.out.println("Nama mahasiswa 1: " + mahasiswa1.getNama());
      System.out.println("Nama mahasiswa 2: " + mahasiswa2.getNama());
  }
}
