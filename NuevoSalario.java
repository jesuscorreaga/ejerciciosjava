import java.util.Scanner;

public class NuevoSalario {
  public static void main(String[] args) {
    Scanner rc = new Scanner(System.in);
    int salario = 0, nuevoSalario = 0, aumento = 0;
    System.out.println("Ingrese su anterior salario para conocer el incremento");
    salario = rc.nextInt();
    aumento = (int) (salario * 0.25);
    nuevoSalario = salario + aumento;
    System.out.println("El nuevo salario es: " + nuevoSalario);

}
}
