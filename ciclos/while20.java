package ciclos;

import java.util.Scanner;

public class while20 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, mayor = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;
    System.out.println(
        "Ingrese un número, el programa finalizara cuando inserte un número impar, se mostrara el número mayor y el menor.");
    num = sc.nextInt();
    while (num % 2 == 0) {
      System.out.println("Ingrese otro número par para continuar o un impar para terminar el programa.");
      num = sc.nextInt();
      if (num > mayor) {
        mayor = num;
      } else if (num < menor) {
        menor = num;
      }
    }
    System.out.println("El número mayor es: " + mayor + " y el menor es: " + menor);
  }
}
