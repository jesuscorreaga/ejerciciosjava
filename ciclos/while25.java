package ciclos;

import java.util.Scanner;

public class while25 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, minutos = 0, segundos = 0, horas = 0, original = 0;
    System.out.println("Ingrese el número que desea calcular.");
    num = sc.nextInt();
    original = num;

    while (num >= 3600) {
      horas = horas + 1;
      num = num - 3600;
    }
    while (num >= 60) {
      minutos = minutos + 1;
      num = num - 60;
    }
    segundos = num;
    System.out.println("El número "+ original + " corresponde a: " + " horas: " + horas + " minutos: " + minutos + " segundos: " + segundos);
  }
}
