import java.util.Scanner;
public class student {

    Scanner masukan = new Scanner(System.in);
    public class Mahasiswa{
        private String Nama;
        private String Nim;
        private String Kelamin;
        private int Usia;
        
        public String GetNama(){
            return this.Nama;
        }
        public String GetNim(){
            return this.Nim;
        }        
        public String GetKelamin(){
            return this.Kelamin;
        }
        
        public int GetUsia(){
            return this.Usia;
        }
        
        public void setNama(String tmp){
            this.Nama=tmp;
        }
        
        public void setNim(String tmp){
            this.Nim=tmp;
        }
        public void setKelamin(String tmp){
            this.Kelamin=tmp;
        }
        public void setUsia(int tmp){
            this.Usia=tmp;
        }
    }
        
   
    public static void main(String[] args) {
        student  cc = new student ();
        Mahasiswa mhs = cc.new Mahasiswa();
        
        System.out.println("=======================================");
        System.out.println("Masukkan Data Mahasiswa");
        
        System.out.print("NIM: ");
        String ls_nim = cc.masukan.next();
        
        System.out.print("Nama: ");
        String ls_nama = cc.masukan.next();
        
        System.out.print("Jenis Kelamin: ");
        String ls_Kelamin = cc.masukan.next();
        
        System.out.print("Usia: ");
        int li_usia = cc.masukan.nextInt();
        
        
        mhs.setNama(ls_nama);
        mhs.setNim(ls_nim);
        mhs.setKelamin(ls_Kelamin);
        mhs.setUsia(li_usia);
        
        System.out.println("=======================================");
        System.out.println("Hasil Input Data Mahasiswa");
        System.out.println("=======================================");
        
        System.out.println("NIM : "+mhs.GetNim());
        System.out.println("Nama : "+mhs.GetNama());
        System.out.println("Kelamin : "+mhs.GetKelamin());
        System.out.println("Usia : "+mhs.GetUsia());
        
    }
    
}