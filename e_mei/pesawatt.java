class Pesawat{
  int sayap =2;
  void terbang(){
    System.out.println("terbang");
  }
  void mendarat(){
    System.out.println("mendarat");
  }
  }

class PesawatTempur extends Pesawat{
    int rudal = 4;

    void manuver(){
      System.out.println("manuver");
    }
  }

  public class pesawatt{
    public static void main(String[] args) {
      Pesawat boeing = new Pesawat();
      boeing.terbang();
      boeing.mendarat();
      //boeing.manuver();  => akan error karena method terletak di child class

      PesawatTempur f15 = new PesawatTempur();
      f15.manuver();
      f15.terbang();
      f15.mendarat();

    }
  }