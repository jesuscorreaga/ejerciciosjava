import java.util.Scanner;

public class promedio {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int nota1 = 0, nota2 = 0, nota3 = 0, promedio = 0, clases = 0, inasistencias = 0, nota = 10, notaF= 0, fallas = 0;
    System.out.println("Ingrese la nota número 1: ");
    nota1 = sc.nextInt();
    System.out.println("Ingrese la nota número 2: ");
    nota2 = sc.nextInt();
    System.out.println("Ingrese la nota número 3: ");
    nota3 = sc.nextInt();
    System.out.println("Ingrese el número total de clases");
    clases = sc.nextInt();
    System.out.println("Ingrese el número total de inasistencias");
    inasistencias = sc.nextInt();

    promedio = (nota1 + nota2 + nota3)/3;
    notaF = (promedio * 100)/10;
    fallas = (inasistencias * 100)/clases;

    if (notaF >= 70 && fallas <=15) {
      System.out.println("Aprobado");
    } else {
      System.out.println("Desaprobado");
    }
  }
}
