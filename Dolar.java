import java.util.Scanner;

public class Dolar {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int peso = 0;
    float dolar = 0;
    System.out.println("Ingrese la cantidad de peso que desea convertir a dolar. ");
    peso = sc.nextInt();
    dolar = peso * 0.00026f;
    System.out.println("El valor de: " + peso + "$COP en dolares es: " +  dolar);
  }
}
