package ciclos;

import java.util.Scanner;

public class for1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0;
    int cubo = 0, tercera = 0;

    for (int i = 1; i <= 10; i++) {
      System.out.println("Ingrese un número para conocer el cubo y la tercera. ");
      num = sc.nextInt();
      cubo = num * num;
      tercera = num * num * num;
      System.out.println("El cubo de " + num + " es: " + cubo + " y la tercera es " + tercera);

    }

  }
}
