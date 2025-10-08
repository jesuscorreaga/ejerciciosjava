package ciclos;

import java.util.Scanner;

public class for27 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int counter15 = 0, counter50 = 0, counter2545 = 0, counterMayores0 = 0, promedioPositivo = 0, num = 0,
        sumaPositivos = 0;
    System.out.println(
        "Ingrese un número para que el programe calcule cuántos fueron menores de 15, cuántos fueron mayores de 50, cuántos estan entre 25 y 45, cuántos mayores a 0 y el promedio de los positivos");
    for (int i = 1; i <= 5; i++) {
      System.out.println("Ingrese un número");
      num = sc.nextInt();
      if (num < 15) {
        counter15++;
      }
      if (num > 50) {
        counter50++;
      }
      if (num >= 25 && num <= 45) {
        counter2545++;
      }
      if (num > 0) {
        counterMayores0++;
        sumaPositivos += num;

      }
      if (counterMayores0 > 0) {
        promedioPositivo = sumaPositivos / counterMayores0;
      }

    }
    System.out.println("Menores de 15: " + counter15);
    System.out.println("Mayores de 50: " + counter50);
    System.out.println("Entre 25 y 45: " + counter2545);
    System.out.println("Mayores de 0: " + counterMayores0);
    System.out.println("Promedio positivos: " + promedioPositivo);
  }
}
