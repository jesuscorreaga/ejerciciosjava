import java.util.Scanner;

public class numeros {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num1 = 0, num2 = 0, num3 = 0;
    System.out.println("Ingrese un número ");
    num1 = sc.nextInt();
    System.out.println("Ingrese un número ");
    num2 = sc.nextInt();
    System.out.println("Ingrese un número ");
    num3 = sc.nextInt();

    if (num1 == num2 && num2 == num3) {
      System.out.println("Los tres números son iguales");
    } else if (num1 == num2 || num1 == num3 || num2 == num3) {
      System.out.println("Al menos hay dos números iguales");
    } else {
      // Ordenar de menor a mayor
      int menor = Math.min(num1, Math.min(num2, num3));
      int mayor = Math.max(num1, Math.max(num2, num3));
      int medio = num1 + num2 + num3 - menor - mayor;

      System.out.println(menor + " " + medio + " " + mayor);
    }

  }
}
