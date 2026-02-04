package b_februari;
public class materiArray {
  public static void main(String[] args) {

    int [] nilai = {1,2,3,4,5};

    for (int x = 0; x<nilai.length;x++)
    System.out.println("indeks " + x + " = " + nilai[x] );

  int [] nilai2 = new int [4];
  nilai2 [0] =1;
  nilai2 [1] =2;
  nilai2 [2] =3;
  nilai2 [3] =4;
  // nilai2 [4] =5;
  // nilai2 [5] =6;

  System.out.println(nilai2[1]);

  String [] nama = {"aaa","bbb","ccc"};
  System.out.println(nama [2]);


}
}

