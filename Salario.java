import java.util.Scanner;

public class Salario {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int horas = 0, valorH = 0, salario;
    System.out.println("Ingrese las horas totales trabajadas ");
    horas = sc.nextInt();
    System.out.println("Ingrese el valor de la hora trabajada ");
    valorH = sc.nextInt();
    salario = horas * valorH;
    System.out.println("El salario de este mes es de: " + salario);
  }
}
