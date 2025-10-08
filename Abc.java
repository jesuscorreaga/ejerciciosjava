import java.util.Scanner;

public class Abc {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = 0, b = 0, c = 0;
    System.out.println("Ingrese el valor de a ");
    a = sc.nextInt();
    System.out.println("Ingrese el valor de b ");
    b = sc.nextInt();
    c = a;
    a = a + b - c;
    b = a + c - b;
    System.out.println("El valor de a es: " + a + " el valor de b es: " + b + " y el valor de c es: " + c);
  }
}
