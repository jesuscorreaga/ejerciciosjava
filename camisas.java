import java.util.Scanner;

public class camisas {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int camisasN = 0, camisasB = 0, camisasO = 0, precioF = 0, camisasByN = 0, descuento = 0, precioCamisa = 10000,
        descuentoBN = 0, precioBN = 0;
    System.out.println("Cuántas camisas negras compro? ");
    camisasN = sc.nextInt();
    System.out.println("Cuántas camisas blancas compro? ");
    camisasB = sc.nextInt();
    System.out.println("Cuántas camisas de otro color compro? ");
    camisasO = sc.nextInt();
    camisasByN = camisasB + camisasN;
    if (camisasByN >= 3) {
      precioBN = camisasByN * precioCamisa;
      descuento = (int) (precioBN * 0.2f);
      descuentoBN = precioBN - descuento;
    } else {
      precioBN = camisasByN * precioCamisa;
      descuento = (int) (precioBN * 0.15f);
      descuentoBN = precioBN - descuento;
    }
    int precioO = 0, descuentoO = 0;
    precioO = camisasO * precioCamisa;
    descuento = (int) (precioO * 0.1f);
    descuentoO = precioO - descuento;

    precioF = descuentoBN + descuentoO;
    System.out.println("El costo final de la compra de " + camisasB + " camisas blancas " + camisasN
        + " camisas negras  y " + camisasO + " camisas de otro color es de : $" + precioF);
  }
}
