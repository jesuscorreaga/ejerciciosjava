import java.util.Scanner;

public class imeca {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int lunes = 0, martes = 0, miercoles = 0, jueves = 0, viernes = 0, promedio = 0, multa = 0, producidoSemana = 0;
    System.out.println("Ingrese los puntos IMECAS producidos los días de la semana para conocer si debe pagar multa o no");
    System.out.println("Lunes: ");
    lunes = sc.nextInt();
    System.out.println("Martes: ");
    martes = sc.nextInt();
    System.out.println("Miercoles: ");
    miercoles = sc.nextInt();
    System.out.println("Jueves: ");
    jueves = sc.nextInt();
    System.out.println("Viernes: ");
    viernes = sc.nextInt();


    promedio = (lunes + martes + miercoles +jueves + viernes)/5;

    if (promedio >= 170) {
      System.out.println("Ingrese el monto en $ produccido a la semana");
      producidoSemana = sc.nextInt();
      multa = producidoSemana /2;
      System.out.println("La empresa debera cesar de toda actividad por una semana y debera pagar una multa de $" + multa);
    } else{
      System.out.println("La empresa esta libre de multas");
    }
  }
}
