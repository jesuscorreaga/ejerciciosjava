package ciclos;

import java.util.Scanner;
public class while19 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, n1 = 1, n2 = 2, suma = 0, i = 1, auxiliar = 0;
    String secuencia = "";
    System.out.println("Ingrese un número para conocer sus succesiones en Fibonnacci.");
    num = sc.nextInt();
    while (i <= num) {
      secuencia += n1 + " ";
      auxiliar = n1;
      suma = n1 + n2;
      n1 = n2;
      n2 = suma;
      i++;
      

    }
    System.out.println(secuencia);
  }
}
