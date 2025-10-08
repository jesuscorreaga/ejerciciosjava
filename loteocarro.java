import java.util.Scanner;

public class loteocarro {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double costo = 0, devaluacion = 0, valoricacion = 0, valorAuto = 0, valorTerreno = 0;
    int años = 3;
    System.out.println("Ingrese el precio que pagara por cualquiera de los dos");
    costo = sc.nextInt();
    System.out.println("Ingrese el valor anual que se devalua el vehiculo");
    devaluacion = sc.nextInt();
    System.out.println("Ingrese el valor anual en el que se valoriza el terreno");
    valoricacion = sc.nextInt();
    valorAuto = (costo * devaluacion / 100) * años;
    valorTerreno = (costo * valoricacion / 100) * años;

    if (valorAuto > (valorTerreno/2)) {
      System.out.println("No deberías comprar el vehiculo");
    } else{
      System.out.println("Definitivamente deberías comprarlo");
    }

  }
}
