import java.util.Scanner;

public class NotaFinal {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float parcial1 = 0, parcial2 = 0, parcial3 = 0, nFinal = 0, trabajo = 0, definitiva = 0, promedio = 0;
    System.out.println("Ingrese la nota del primer parcial.");
    parcial1 = sc.nextFloat();
    System.out.println("Ingrese la nota del segundo parcial.");
    parcial2 = sc.nextFloat();
    System.out.println("Ingrese la nota del tercer parcial.");
    parcial3 = sc.nextFloat();
    System.out.println("Ingrese la nota del examen final.");
    nFinal = sc.nextFloat();
    System.out.println("Ingrese la nota del trabajo final.");
    trabajo = sc.nextFloat();
    promedio = (parcial1 + parcial2 + parcial3)/3 * 0.55f;
    nFinal = nFinal * 0.3f;
    trabajo = trabajo * 0.15f;
    definitiva = promedio + nFinal + trabajo;
    System.out.println("La nota definitiva es: " + definitiva);
  }
}
