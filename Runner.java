import java.util.Scanner;

public class Runner {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int lunes = 0, miercoles = 0, viernes = 0, promedio = 0;
    System.out.println("Ingrese el tiempo obtenido el día lunes");
    lunes = sc.nextInt();   
    System.out.println("Ingrese el tiempo obtenido el día miercoles");
    miercoles = sc.nextInt(); 
    System.out.println("Ingrese el tiempo obtenido el día viernes");
    viernes = sc.nextInt();
    promedio = (lunes + miercoles + viernes)/3;
    System.out.println("Su tiempo promedio es de: " + promedio);
  }
}
