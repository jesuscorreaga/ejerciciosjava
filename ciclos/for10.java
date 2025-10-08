package ciclos;

import java.util.Scanner;

public class for10 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int tiempo = 0;
    boolean apto = true;

    for (int i = 1; i <= 10; i++) {
      System.out.println("Ingrese el tiempo de la vuelta # " + i);
      tiempo = sc.nextInt();
      if (tiempo > 16) {
        System.out.println("Hizo más de 16 minutos el día # " + i);
        apto = false;
        break;
      }
    }
    if (apto) {
      System.out.println("Usted es apto para correr 5km");
    } else {
      System.out.println("Usted no es apto.");
    }
  }
}
