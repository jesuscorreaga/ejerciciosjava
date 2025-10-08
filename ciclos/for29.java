package ciclos;

import java.util.Scanner;

public class for29 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int galonesTotales = 0, precio = 10000, galonesPersona = 0, diezClientes = 0, galon = 0, precio10 = 0;
    System.out.println(
        "Ingrese los datos solicitados para saber cuantos galones consumieron los ultimos 30 clientes y cuanto dinero se recaudo con los ultimos 10");
    for (int i = 1; i <= 30; i++) {
      System.out.println("Ingrese la cantidad de galones que consumio el cliente # " + i);
      galon = sc.nextInt();
      galonesTotales += galon;
      if (i > 20) {
        diezClientes += galon;
      }
    }
    precio10 = diezClientes * precio;
    System.out.println("Cantidad total de galones: " + galonesTotales);
    System.out.println("Dinero recaudado de los últimos 10 clientes: $" + precio10);

  }
}
