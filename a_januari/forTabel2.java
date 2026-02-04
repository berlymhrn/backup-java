package a_januari;
public class forTabel2 {
  public static void main(String[] args) {
    int i,y,hasil;

        for(i=1;i<=4; i++){
      for(y=12;y>=3; y=y-3){
        hasil = i*y;
        System.out.println(i +"x"+y+"="+hasil);
      }
    }
  }
}
