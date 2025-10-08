import java.util.Scanner;

public class Colegio2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    /// Mat

    System.out.println("Ingrese la nota del examen de matemáticas. ");
    float examenM = sc.nextFloat();

    float sumaTareasM = 0;
    for (int i = 1; i <= 3; i++) {
      System.out.println("Ingrese la nota de la tarea " + i + " de matemáticas");
      sumaTareasM += sc.nextFloat();
    }
    float tareasM = sumaTareasM / 3;
    float promedioM = (examenM * 0.9f) + (tareasM * 0.1f);

    /// Química

    System.out.println("Ingrese la nota del examen de química");
    float examenQ = sc.nextFloat();

    float sumaTareasQ = 0;
    for (int i = 1; i <= 3; i++) {
      System.out.println("Ingrese la nota de la tarea n " + i + " de química");
      sumaTareasQ += sc.nextFloat();
    }
    float tareasQ = sumaTareasQ /3;
    float promedioQ = (examenQ * 0.85f) + (tareasQ * 0.15f);

    System.out.println("Ingrese la nota del examen de física");
    float examenF = sc.nextFloat();
    float sumaTareasF = 0;
    for ( int i = 1; i <=2; i++){
      System.out.println("Ingrese la nota n " + i + " de física");
      sumaTareasF += sc.nextFloat();
    }
    float tareasF = sumaTareasF /2;
    float promedioF = ( examenF * 0.8f) + (tareasF * 0.2f);

    float promedioG = ( promedioF + promedioM + promedioQ) /3;

    System.out.println("El promedio de Matemáticas es: " + promedioM);
    System.out.println("El promedio de Física es: " + promedioF);
    System.out.println("El promedio de Química es: " + promedioQ);
    System.out.println("El promedio de general es: " + promedioG);
  }
}
