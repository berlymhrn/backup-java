package dasar;
class Mahasiswa{                                        //ini parents 
  String nama;

  void display(){                                     //ini method. method dibuat di dalam class parents
    System.out.println("Nama : " + this.nama);    
  }
}
class MahasiswaJuga extends Mahasiswa{              //ini child, kata extends berfungsi menunjukkan class child 
  //child akan berisi atribut dan method yg sama dgn parents,
  //namun child juga dapat ditambahi atribut dan method yg lebih spesisik dari parents class (menggunakan metode overriding)
}
public class pewarisan {
  public static void main(String[] args) {
    Mahasiswa mahasiswa1 = new Mahasiswa();                //ini untuk membuat objek parents
    mahasiswa1.nama = "Ucup";                             // ini untuk deklarasi atribut
    mahasiswa1.display();                                // ini untuk memanggil method 

    MahasiswaJuga mahasiswa2 = new MahasiswaJuga();    //ini untuk membuat objek child
    mahasiswa2.nama = "Budi";                         //ini untuk deklarasi atribut
    mahasiswa2.display();                            // ini untuk memanggil method mahasiswa (parents)
  }
}
