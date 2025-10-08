package ciclos;

import java.util.Scanner;

public class while15 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, producto = 1;
    String fin = "";
    System.out.println("Ingrese otro número ( o 'f' si desea conocer el producto).");
    fin = sc.next().toLowerCase();
    while (!fin.equals("f")) {
      num = Integer.parseInt(fin);
      producto *= num;
      System.out.println("Ingrese otro número ( o 'f' si desea conocer el producto).");
      fin = sc.next().toLowerCase();

    }
    System.out.println("El producto es: " + producto);
  }
}
