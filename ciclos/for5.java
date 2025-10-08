package ciclos;

import java.util.Scanner;

public class for5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int notas = 0, notaMedia = 0, notaBaja = 10, nota = 0;

    for (int i = 1; i <= 10; i++) {
      System.out.println("Ingrese la nota del alumno n " + i + " :");
      nota = sc.nextInt();
      if (nota >= 0 && nota <= 10) {

        notas += nota;

        if (nota <= notaBaja) {
          notaBaja = nota;
        }
      } else {
        System.out.println("Has ingresado una nota erronea, intentalo de nuevo");
        i--;
      }

    }
    notaMedia = notas / 10;
    System.out.println("La nota media es de: " + notaMedia + " la nota más baja es: " + notaBaja);
  }
}
