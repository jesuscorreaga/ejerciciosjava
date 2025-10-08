package ciclos;

import java.util.Scanner;

public class for6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int multiplicando = 0, multiplicador = 0, producto = 0;
    System.out.println("Ingrese un número para que sea la base de la multiplicación");
    multiplicando = sc.nextInt();
    System.out.println("Ingrese un número para que sea el multiplicador");
    multiplicador = sc.nextInt();
    for (int i = 1; i <= multiplicador; i++) {
      producto = multiplicando * i;
      System.out.println("Base: " + multiplicando + " * " + i + " = " + producto);
    }
  }
}
