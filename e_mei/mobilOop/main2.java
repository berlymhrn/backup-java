package mobilOop;
public class main2 {
  public static void main(String[] args) {
    mobil avanza = new mobil ();
    avanza.maju();
    avanza.mundur();
    avanza.belok();

    System.out.println("mesin : "+avanza.mesin);
    System.out.println("roda : "+ avanza.roda);
    System.out.println("body :"+ avanza.body);
  }
}
