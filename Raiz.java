import java.util.Scanner;

public class Raiz {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num1 = 0, num2 = 0, num3 = 0, num4= 0, raiz = 0, suma = 0;
    System.out.println("Ingrese el primer número");
    num1 = sc.nextInt();
    System.out.println("Ingrese el segundo número");
    num2 = sc.nextInt();
    System.out.println("Ingrese el tercer número");
    num3 = sc.nextInt();
    System.out.println("Ingrese el cuarto número");
    num4 = sc.nextInt();
    suma = num1 + num2 + num3 + num4;
    raiz = (int) Math.sqrt(suma);
    System.out.println("La raiz cuadrada de " + suma + " es " + raiz);
  }
}
