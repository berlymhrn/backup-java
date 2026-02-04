package dasar;
class Mahasiswa{
  String nama;    //deklarasi atribut
  String jurusan; //deklarasi atribut

  Mahasiswa(String inputNama,String inputJurusan){    //kosntruktor dgn parameter
    nama = inputNama;             //inisialisasi atau pengisian atribut nama dgn parameter inputNama
    jurusan = inputJurusan;      //inisialisasi atau pengisian atribut nama dgn parameter inputJurusan
    System.out.println(nama);
    System.out.println(jurusan);
  }
}
public class konstruktor {
  public static void main(String[] args) {
    
    Mahasiswa mahasiswa1 = new Mahasiswa("Ucup","Teknik mesin");      //membuat objek & mengisi parameter 
    Mahasiswa mahasiswa2 = new Mahasiswa("Budi","Teknik industri");   //membuat objek & mengisi parameter 
  }
}
