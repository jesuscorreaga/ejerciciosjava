package ciclos;

import java.util.Scanner;

public class for7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int peso = 0, edad = 0, cantidadN = 0,
        cantidadJ = 0, cantidadA = 0, cantidadV = 0, pesosN = 0, pesosJ = 0, pesosA = 0, pesosV = 0;
    double promedioPN = 0, promedioPJ = 0, promedioPA = 0, promedioPV = 0;

    System.out.println(
        "El siguiente programa revisa el promedio de los pesos de niños, jovenes, adultos y ancianos del barrio. ");

    for (int i = 1; i <= 50; i++) {
      System.out.println("Ingrese la edad de la persona");
      edad = sc.nextInt();
      System.out.println("Ingrese el peso,");
      peso = sc.nextInt();
      if (edad >= 0 && edad <= 12) {
        cantidadN++;
        pesosN += peso;
        promedioPN = (double) pesosN / cantidadN;

      } else if (edad >= 13 && edad <= 29) {
        cantidadJ++;
        pesosJ += peso;
        promedioPJ = (double) pesosJ / cantidadJ;

      } else if (edad >= 30 && edad <= 59) {
        cantidadA++;
        pesosA += peso;
        promedioPA = (double) pesosA / cantidadA;

      } else {
        cantidadV++;
        pesosV += peso;
        promedioPV = (double) pesosV / cantidadV;
      }
    }
    System.out.println("Promedio peso niños: " + promedioPN);
    System.out.println("Promedio peso jovenes: " + promedioPJ);
    System.out.println("Promedio peso adultos: " + promedioPA);
    System.out.println("Promedio peso ancianos: " + promedioPV);
  }
}
