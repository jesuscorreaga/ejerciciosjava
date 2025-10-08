package ciclos;

import java.util.Scanner;

public class for30 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double pesoAnterior = 0, pesoPromedio = 0, pesoActual = 0, diferencia = 0;
    int miembros = 5;
    int basculas = 10;

    System.out.println("Club contro contra la obesidad - Control de peso");
    // Bucle para cada miembro
    for (int i = 1; i <= 5; i++) {
      double sumaPesos = 0; // Acumula los 10 pesos

      System.out.println("Miembro # " + i);
      // Solicitar peso de las 10 básculas
      for (int j = 1; j <= 10; j++) {
        System.out.println("Ingrese el peso de la bascula # " + j + " : ");
        pesoActual = sc.nextDouble();
        sumaPesos += pesoActual;
      }
      // Calcula el promedio del peso actual
      pesoPromedio = sumaPesos / basculas;
      // Solicitamos peso anterior
      System.out.println("Ingrese su peso anterior.");
      pesoAnterior = sc.nextDouble();
      // Calculamos la diferencia
      diferencia = pesoPromedio - pesoAnterior;
      // Le decimos si subio o Bajo
      if (diferencia > 0) {
        System.out.printf("Subió %.2f kilos", diferencia);
      } else if (diferencia < 0) {
        // Muestra en pantalla el mensaje "BAJÓ X.XX kilos" con dos decimales, usando el
        // valor absoluto de la diferencia para evitar signos negativos
        System.out.printf("Bajó %.2f kilos", Math.abs(diferencia));
      } else {
        System.out.println("No tuvo cambios");
      }
    }

  }
}
