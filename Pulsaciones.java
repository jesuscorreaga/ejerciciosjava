import java.util.Scanner;

public class Pulsaciones {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int edad = 0, pulsaciones = 0;
    System.out.println("Ingrese su edad para conocer sus pulsaciones por cada 10 segundos de ejercicio. ");
    edad = sc.nextInt();
    pulsaciones = (220 -edad)/10;
    System.out.println("Tus pulsaciones son de : " + pulsaciones);
  }
}
