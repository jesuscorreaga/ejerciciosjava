package ciclos;

import java.util.Scanner;

public class for28 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n;

    System.out.println("Ingrese un número, el programa mostrará los primos gemelos entre 2 y ese número:");
    n = sc.nextInt();

    // Recorremos todos los números desde 2 hasta n-2
    // (porque vamos a comparar cada número con su siguiente +2)
    for (int i = 2; i <= n - 2; i++) {

      // Si i es primo y (i + 2) también lo es, son primos gemelos
      if (esPrimo(i) && esPrimo(i + 2)) {
        System.out.println("(" + i + ", " + (i + 2) + ")");
      }
    }
  }

  // Función auxiliar para verificar si un número es primo
  public static boolean esPrimo(int num) {
    if (num < 2) {
      return false;
    }
    for (int i = 2; i <= Math.sqrt(num); i++) {
      if (num % i == 0) {
        return false;
      }
    }
    return true;
  }
}
