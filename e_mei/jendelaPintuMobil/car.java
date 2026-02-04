package jendelaPintuMobil;
public class car {
  door pintu;
  car(){
    pintu = new door();
  }
  public void bukaPintu(){
    System.out.println("buka pintu");
  }
  public void bukaJendela(){
    pintu.bukaJendela();
  }
}