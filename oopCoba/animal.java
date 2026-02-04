public class animal {     //ini class untuk membuat objek 
  String nama;            //di dalam class ada attribut berfungsi untuk deklarasi variabel untuk objek
  int umur;
  String jenishidup;

  public void setNama(String nama){   //didalam class juga terdapat method 
    this.nama = nama;
  }
  public void setUmur(int umur){
    this.umur = umur;
  }
  public void setJenisHidup(String jenisHidup){
    this.jenishidup = jenisHidup;
  }

  public static void main(String[] args) {
    animal jerapah = new animal ();
    animal kijang = new animal ();
    animal gajah = new animal ();
    animal beruang = new animal ();
  }
}
