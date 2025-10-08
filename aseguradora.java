import java.util.Scanner;

public class aseguradora {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int monto = 0, cuota = 0;
    System.out.println("Ingrese el monto de la fianza para conocer su cuota. ");
    monto = sc.nextInt();
    if (monto > 50000){
      cuota = (int) (monto * 0.02f);
    } else {
      cuota = (int) (monto * 0.03f);
    }

    System.out.println("El valor a pagar es de: $" + cuota);

  }
}
