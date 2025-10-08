package ciclos;

import java.util.Scanner;

public class while14 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int dividendo, divisor, cociente = 0;

    System.out.println("Ingrese el dividendo:");
    dividendo = sc.nextInt();
    System.out.println("Ingrese el divisor:");
    divisor = sc.nextInt();

    int originalDividendo = dividendo; // Para mostrar al final

    System.out.println("\nProceso de restas sucesivas:");
    while (dividendo >= divisor) {
      System.out.println(dividendo + " - " + divisor + " = " + (dividendo - divisor));
      dividendo -= divisor;
      cociente++;
    }

    System.out.println("\n" + originalDividendo + " ÷ " + divisor + " = " + cociente + " (residuo " + dividendo + ")");
  }
}
