import java.util.Scanner;

public class Descuento15 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int compra = 0, total = 0, descuento = 0;
    System.out.println("Ingrese el valor total de la compra. ");
    compra = sc.nextInt();
    descuento = (int) (compra * 0.15);
    total = compra - descuento;
    System.out.println("El costo total es de: $" + total);
  }
}
