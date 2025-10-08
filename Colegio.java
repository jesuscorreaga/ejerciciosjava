import java.util.Scanner;

public class Colegio {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float examenM = 0, tarea1M = 0, tarea2M = 0, tarea3M = 0, promedioM = 0, tareasM = 0, examenF = 0, tarea1F = 0,
        tarea2F = 0, promedioF = 0, tareasF = 0, examenQ = 0, tarea1Q = 0, tarea2Q = 0, tarea3Q = 0, promedioQ = 0,
        tareasQ = 0, promedioG = 0;
    System.out.println("Ingrese la nota del examen de Matemáticas");
    examenM = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la primera tarea de matemáticas");
    tarea1M = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la segunda tarea de matemáticas");
    tarea2M = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la tercera tarea de matemáticas");
    tarea3M = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de Quimica");
    examenQ = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la primera tarea de química");
    tarea1Q = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la segunda tarea de química");
    tarea2Q = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la tercera tarea de química");
    tarea3Q = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de física");
    examenF = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la primera tarea de física");
    tarea1F = sc.nextFloat();
    System.out.println("Ingrese la nota del examen de la segunda tarea de física");
    tarea2F = sc.nextFloat();
    examenM = examenM * 0.9f;
    tareasM = (float) ((tarea1M + tarea2M + tarea3M) / 3) * 0.10f;
    promedioM = examenM + tareasM;
    examenF = examenF * 0.8f;
    tareasF = (float) ((tarea1F + tarea2F) / 2) * 0.20f;
    promedioF = examenF + tareasF;
    examenQ = examenQ * 0.85f;
    tareasF = (float) ((tarea1Q + tarea2Q + tarea3Q) / 3) * 0.20f;
    promedioQ = examenQ + tareasQ;
    promedioG = (promedioF + promedioM + promedioQ) / 3;
    System.out.println("Promedio de Matemáticas: " + promedioM);
    System.out.println("Promedio de Física: " + promedioF);
    System.out.println("Promedio de Química: " + promedioQ);
    System.out.println("Promedio General: " + promedioG);

  }

}
