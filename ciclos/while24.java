package ciclos;

import java.util.Scanner;

public class while24 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, mayor5 = 0, menor3 = Integer.MAX_VALUE;

    System.out.println(
        "Ingrese un número, el programa finalizara si inserta el 1, y mostrara en pantalla el mayor multiplo de 5 y el menor de 3");
    num = sc.nextInt();
    while (num != 1) {
      System.out.println("Ingrese otro numero.");
      num = sc.nextInt();
      if (num % 5 == 0) {
        if (num > mayor5) {
          mayor5 = num;
        }
      }
      if (num % 3 == 0) {
        if (num < menor3) {
          menor3 = num;
        }
      }
    } 
    System.out.println("El multiplo mayor de 5 es: " + mayor5);
    System.out.println("El multiplo menor de 3 es: " + menor3);
  }
}
