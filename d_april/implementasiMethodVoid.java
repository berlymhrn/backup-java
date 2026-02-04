public class implementasiMethodVoid {
  public static void main(String[] args) {
  //instansiasi objek karyawan
  karyawan Karyawan001 = new karyawan();
  //mengisi data pada objeck karyawan
  Karyawan001.ID = "K001";
  Karyawan001.nama = "Agus Ramadhan";
  Karyawan001.divisi = "Keuangan";
  Karyawan001.gaji = 1850000;
  //memanggil method cetakData();
  Karyawan001.cetakData();
  }
  }