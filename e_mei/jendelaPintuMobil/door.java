package jendelaPintuMobil;
public class door {
  window jendela;
  door (){
    jendela = new window();
  }
  void bukaJendela () {
    System.out.println("buka jendela");
  }
  void tutupJendela (){
    System.out.println("tutup jendela");
    jendela.tutupKaca();
  }
 }