import java.util.Scanner;

public class CompraAutoTerreno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double costo, tasaDevaluacion, tasaIncremento;
        int años = 3;

        System.out.print("Ingrese el costo inicial del auto/terreno: ");
        costo = sc.nextDouble();

        System.out.print("Ingrese la tasa de devaluación anual del auto (ej. 0.10 para 10%): ");
        tasaDevaluacion = sc.nextDouble();

        System.out.print("Ingrese la tasa de incremento anual del terreno (ej. 0.15 para 15%): ");
        tasaIncremento = sc.nextDouble();

        // Cálculo valores finales
        double valorAuto = costo * Math.pow(1 - tasaDevaluacion, años);
        double valorTerreno = costo * Math.pow(1 + tasaIncremento, años);

        // Devaluación e incremento
        double devaluacion = costo - valorAuto;
        double incremento = valorTerreno - costo;

        // Decisión
        if (devaluacion <= incremento / 2) {
            System.out.println("Conviene comprar el automóvil.");
        } else {
            System.out.println("Conviene comprar el terreno.");
        }

        sc.close();
    }
}
