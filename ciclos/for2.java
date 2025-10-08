package ciclos;

import java.util.Scanner;

public class for2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0;
    String positivos = "";

    for (int i = 1; i <= 10; i++) {
      System.out.println("Ingrese un número, solo se imprimiran los números positivos. ");
      num = sc.nextInt();
      if (num > 0) {
        positivos += num + " ";
      }
    }
    if (!positivos.isEmpty()) {
      System.out.println("Los números positivos ingresados son: " + positivos);
    } else {
      System.out.println("No agregaste ningún número positivo");
    }

  }
}
