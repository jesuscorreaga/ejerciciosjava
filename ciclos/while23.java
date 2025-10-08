package ciclos;

import java.util.Scanner;

public class while23 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = 0, i = 0, resultado = 0, factorialN = 1, factorialI = 1, index = 1, factorialNI = 1;
    System.out.println("Ingrese el valor de N.");
    n = sc.nextInt();
    System.out.println("Ingrese el valor de I");
    i = sc.nextInt();
    if (i > n) {
      System.out.println("No sé puede calcular si i es mayor a n.");

    } else {
      while (index <= n) {
        factorialN = factorialN * index; // multiplica el valor acumulado por el índice actual
        index++; //Avanza al siguiente número
      }
      index = 1; //Reinicia el contador
      while (index <= i) {
        factorialI = factorialI * index;
        index++;
      }
      index = 1;
      while (index <= (n - i)) {
        factorialNI = factorialNI * index;
        index++;

      }
    }
    resultado = factorialN / (factorialI * factorialNI); // Aplica la formula (n, i) = n! / (i! * (n - i)!)
    System.out.println("El resultado es: " + resultado);
  }
}
