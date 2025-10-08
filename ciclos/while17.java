package ciclos;

import java.util.Scanner;

public class while17 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int num = 0, original = 0, residuo = 0;
    String binario = "";

    System.out.println("Ingrese el n+umero que desea convertir a binario.");
    num = sc.nextInt();
    original = num;

    if (num == 0) {
      binario = "0";
    } else {
      while (num > 0) {
        residuo = num % 2;
        binario = residuo + binario;
        num = num / 2;
      }
    }
    System.out.println("El número " + original + " en binario es: " + binario);
  }
}
