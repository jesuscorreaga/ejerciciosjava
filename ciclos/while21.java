package ciclos;

import java.util.Scanner;

public class while21 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, suma = 0;
    System.out.println("Ingrese una serie de números hasta que la suma sea 124 o mayor.");

    while (suma <= 124) {
      System.out.println("Ingrese un número1.");
      num = sc.nextInt();
      suma += num;
    }
    System.out.println("La suma fue de: " + suma);
  }
}
