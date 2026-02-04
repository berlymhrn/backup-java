package a_januari;
public class forTabel1 {
  public static void main(String[] args) {
    int i , y,hasil;
    
    for(i=1;i<=4; i++){
      for(y=3;y<=12; y=y+3){
        hasil = i*y;
        System.out.println(i +"x"+y+"="+hasil);
      }
    }
  }

}
