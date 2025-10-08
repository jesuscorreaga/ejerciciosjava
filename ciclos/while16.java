package ciclos;

import java.util.Scanner;

public class while16 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, mayor = 0;
    System.out.println(
        "Ingrese un número, el programa determinara el mayor de los números y terminara si ingresa el número '1'");
    num = sc.nextInt();
    while (num != 1) {

      if (num > mayor) {

        mayor = num;
      }
      System.out.println(
          "Ingrese un número, el programa determinara el mayor de los números y terminara si ingresa el número '1'");
      num = sc.nextInt();
    }
    System.out.println("El número mayor es: " + mayor);

  }
}
