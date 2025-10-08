package ciclos;

import java.util.Scanner;

public class for4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, positivo = 0;
    String numeros = "";
    for (int i = 1; i <= 5; i++) {
      System.out.println("Ingrese un número para convertirlo en positivo");
      num = sc.nextInt();
      if (num < 0) {
        positivo = num * -1;
        numeros += positivo + " ";
      }
    }
    if (!numeros.isEmpty()) {
      System.out.println("Los números son: " + numeros);
    } else {
      System.out.println("Usted no ingreso números negativos");
    }
  }
}
