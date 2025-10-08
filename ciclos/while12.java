package ciclos;

import java.util.Scanner;

public class while12 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, suma = 0;
    System.out.println(
        "Ingrese un número, mientras el número sea positivo se sumaran, cuando ingrese un negativo se mostrara el resultado. ");
    num = sc.nextInt();
    while (num > 0) {

      suma += num;
      System.out.println(
          "Ingrese otro número. ");
      num = sc.nextInt();
    }
    System.out.println("La sumas es: " + suma);
  }
}
