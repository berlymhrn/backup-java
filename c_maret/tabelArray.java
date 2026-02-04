package c_maret;
public class tabelArray{
  public static void main(String[] args) {

    int [] a = new int [4];
    a[0]=1;
    a[1]=2;
    a[2]=3;
    a[3]=4;

    int [] b  = new int [4];
    b[0]=3;
    b[1]=6;
    b[2]=9;
    b[3]=12;

    int [][]c = new int [4][4];

    for(int x=0;x<4;x++){
      System.out.println("============");
      for(int y=0;y<4;y++){
        c [x][y] = a[x]*b[y];
        System.out.printf("%-2s x %2s = %-4s\n",a[x] , b[y] , c[x][y]);
      }
    }
  
    }
    }
  