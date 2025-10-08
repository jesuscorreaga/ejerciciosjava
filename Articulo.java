import java.util.Scanner;

public class Articulo {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int articulo = 0, impuesto = 0, ganancia = 0;
    System.out.println("Ingrese el valor del articulol para conocer el precio final"); 
    articulo = sc.nextInt();
    impuesto = (int) (articulo * 0.3);
    ganancia = articulo + impuesto;
    System.out.println("El valor del articulo debe de ser de: " + ganancia);

  }
}
