package ciclos;

public class for17 {
  public static void main(String[] args) {
    int suma = 0;
    for (int i = 2; i <= 30; i += 3) {
      if (i % 5 == 0) {
        suma += i;
      }
    }
    System.out.println("La suma de los multiplos de 5 es: " + suma);
  }
}
