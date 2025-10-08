package ciclos;

import java.util.Scanner;

public class for8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int pagoCliente = 0, ganancia = 0, pagoDCTO = 0, cantidadKilos = 0, precioKilo = 1500, descuento = 0;
    for (int i = 1; i <= 10; i++) {
      System.out.println("Ingrese la cantidad de naranjas que compro el cliente # " + i);
      cantidadKilos = sc.nextInt();
      if (cantidadKilos >= 10) {
        pagoCliente = cantidadKilos * precioKilo;
        descuento = (int) (pagoCliente * 0.15f);
        pagoDCTO = pagoCliente - descuento;
        ganancia += pagoDCTO;
        System.out.println("El cliente # " + i + "pagara: $" + pagoDCTO);
      } else {
        pagoCliente = cantidadKilos * precioKilo;
        ganancia += pagoCliente;
        System.out.println("El cliente # " + i + "pagara: $" + pagoCliente);
      }

    }
    System.out.println("La tienda ganara un total de: $" + ganancia);
  }
}
