package ciclos;

import java.util.Scanner;

public class for9 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double nota = 0, sumaNotas = 0, promedio = 0;

    for (int i = 1; i <= 7; i++) {
      System.out.println("Ingrese el valor de su nota # " + i);
      nota = sc.nextInt();
      if (nota >= 0 && nota <= 10) {

        sumaNotas += nota;
      } else {
        System.out.println("El valor de la nota es incorrecto, ingrese otra nota");
        i--;
      }
    }

    promedio = sumaNotas / 7;
    System.out.println("El promedio es de: " + promedio);
  }
}
