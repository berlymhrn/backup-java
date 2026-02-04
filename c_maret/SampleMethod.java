package c_maret;
public class SampleMethod{
  static void cetakArray(String[]x)
  {
    for (int z=0;z<x.length;z++){
      System.out.println(x[z]);
    }
  }
    public static void main (String[]a){
      String [] kota = {"solo","semarang","jogja"};
      cetakArray(kota);

      String [] nama = {"amir","budi","jono"};
      cetakArray(nama);
    }
  }