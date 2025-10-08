package ciclos;

import java.util.Scanner;

public class for22 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int suma = 0, num = 0;
    for (int i = 1; i <= 5; i++) {
      System.out.println("Ingrese una secuencia de números, el programa sumara solo los números primos.");
      num = sc.nextInt();
      boolean esPrimo = true;
      if (num <= 1) {
        esPrimo = false;
      } else {
        for (int x = 2; x <= num / 2; x++) { //Esto comprueba que no sea divisible por más numeros, 2, luego 3 y así..
          if (num % x == 0) {
            esPrimo = false;
            break;
          }
        }
      }
      if (esPrimo) {
        suma += num;
      }
    }
    System.out.println("La suma de los números primos es: " + suma);
  }
}