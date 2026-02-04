
class Mahasiswa{
  String nama;        //ini atribut
  String jurusan;    //ini atribut
  double ipk;         // ini atribut
  int umur;           // ini atribut
}
public class oopCoba {
  public static void main(String[] args) {
    Mahasiswa mahasiswa1 = new Mahasiswa();   //ini membuat objek baru
    mahasiswa1.nama = "ucup";
    mahasiswa1.umur = 20;
    mahasiswa1.jurusan = "teknik informatika";

    System.out.println("nama : "+mahasiswa1.nama);
    System.out.println("usia : "+ mahasiswa1.umur);
    System.out.println("jurusan : "+mahasiswa1.jurusan);
    
  }
}
