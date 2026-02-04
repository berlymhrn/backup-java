package a_januari;
public class whileCoba {
  public static void main(String[] args) {
    int i = 1;
    while (i<=4){
      i++;
      
      int y = 3;
      while(y<=12){
        y=y+3;
        int hasil = i*y;
        System.out.println(i+"x"+y+"="+hasil);
      }
    }
  }
}
