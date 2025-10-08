import java.util.Scanner;

public class Grados {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float celsius = 0, farenheint = 0, kelvin = 0;
    System.out.println("Ingrese una temperatura en celsius para convertirla en farenheit y kelvin");
    celsius = sc.nextInt();
    farenheint = (float) ((1.8 * celsius) + 32);
    kelvin = (float) ( celsius + 273.15);
    System.out.println(celsius + " ° C = "  + farenheint + " °F y " + kelvin +  " °K");
  }
}
