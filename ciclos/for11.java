package ciclos;

import java.util.Scanner;

public class for11 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, suma = 0;
    long producto = 1;

    for (int i = 1; i <= 5; i++) {
      System.out.println("Ingrese un número para sumarlo hasta que sean 30 en total los números.");
      num = sc.nextInt();

      suma += num;
      producto *= num;
    }
    System.out.println("La suma es: " + suma);
    System.out.println("El producto es: " + producto);
  }
}
