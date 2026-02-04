package c_maret;
public class arrayDimensi {
  public static void main(String[] args) {

    String [][] kotak = new String [][]{
      {"Indonesia","Jakarta"},
      {"Italia","Roma"},
      {"Prancis","Paris"}
    };
    for(int x=0;x<kotak.length;x++){
      for (int y=0;y<kotak[x].length;y++){
        System.out.println(kotak[x][y]);
      }
    }
  }
}