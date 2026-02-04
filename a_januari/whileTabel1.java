package a_januari;
public class whileTabel1 {
  public static void main(String[] args) {

    int i=1;
    while (i<=4) {
      int y=3;
      while (y<=12) {
        int hasil=i*y;
        System.out.println(i+"x"+y+"="+hasil);
        y=y+3;
      }
      i++;
    }
  }
  
}
