import java.util.Scanner;

public class potencia {

  public static void main(String[] args) {
    Scanner rc = new Scanner(System.in);
    int base = 0, elevado = 0, formula = 0;
    System.out.println("Ingrese el número que desea elevar ");
    base = rc.nextInt();
    System.out.println("Ingrese el exponente ");
    elevado = rc.nextInt();
    formula = (int) Math.pow(base, elevado);
    System.out.println("La potencia es: " + formula);

  }
}