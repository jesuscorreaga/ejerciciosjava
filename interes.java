import java.util.Scanner;

public class interes {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int ingresos = 0, casa = 20000000, enganche = 0, cuotaSinEnganche = 0, cuotaMensual = 0, descuento = 0,
        cuotaSinDescuento = 0;
    String cabezaFamilia = "";
    System.out.println("Cuántos son sus ingresos mensuales?");
    ingresos = sc.nextInt();
    System.out.println("Es ustede cabeza de familia ingrese Si (S) o No (N)");
    cabezaFamilia = sc.next().toLowerCase();

    if (ingresos <= 600000 && cabezaFamilia.equals("s")) {
      enganche = (int) (casa * 0.15f);
      cuotaSinEnganche = casa - enganche;
      cuotaSinDescuento = (cuotaSinEnganche / 120);
      descuento = (int) (cuotaSinDescuento * 0.03f);
      cuotaMensual = cuotaSinDescuento - descuento;
    } else if (ingresos <= 600000 && cabezaFamilia.equals("n")) {
      enganche = (int) (casa * 0.15f);
      cuotaSinEnganche = casa - enganche;
      cuotaSinDescuento = (cuotaSinEnganche / 120);
      cuotaMensual = cuotaSinDescuento;
    } else if (ingresos > 600000 && cabezaFamilia.equals("s")) {
      enganche = (int) (casa * 0.3f);
      cuotaSinEnganche = casa - enganche;
      cuotaSinDescuento = (cuotaSinEnganche / 84);
      descuento = (int) (cuotaSinDescuento * 0.03f);
      cuotaMensual = cuotaSinDescuento - descuento;
    } else {
      enganche = (int) (casa * 0.3f);
      cuotaSinEnganche = casa - enganche;
      cuotaSinDescuento = (cuotaSinEnganche / 84);
      cuotaMensual = cuotaSinDescuento;
    }
    System.out.println("La persona debe pagar $" + enganche + " por concepto de enganche, y cuotas mensuales de $" + cuotaMensual);
  }
}
