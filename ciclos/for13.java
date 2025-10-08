package ciclos;

import java.util.Scanner;

public class for13 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num1, num2, producto = 0;

    System.out.print("Ingrese el primer número: ");
    num1 = sc.nextInt();

    System.out.print("Ingrese el segundo número: ");
    num2 = sc.nextInt();

    System.out.print("Proceso: ");

    for (int i = 1; i <= num2; i++) {
      producto += num1;
      System.out.print(num1);
      if (i < num2) {
        System.out.print(" + ");
      }
    }

    System.out.println(" = " + producto);
  }
}
