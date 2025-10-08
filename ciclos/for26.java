package ciclos;

import java.util.Scanner;

public class for26 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = 0, suma = 0;
    System.out
        .println("Ingresa un número, todos los números impares desde el 1 hasta el número que escogiste se sumaran.");
    n = sc.nextInt();
    for (int i = 1; i <= n; i++) {
      if (i % 2 != 0) {
        suma += i;
      }
    }
    System.out.println("La suma de 1 hasta " + n + " es: " + suma);
  }
}
