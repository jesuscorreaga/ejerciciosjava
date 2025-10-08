import java.util.Scanner;

public class reforestar {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int superficie = 0, pinos = 0, omayeles = 0, cedros = 0, superficiePinos = 0, superficieOmayeles = 0,
        superficieCedros = 0;
    System.out.println("¿Cuál es la superficie del terreno en metros cuadrados? ");
    superficie = sc.nextInt();
    if (superficie > 1000000) {
      superficiePinos = (int) (superficie * 0.7f);
      superficieOmayeles = (int) (superficie * 0.2f);
      superficieCedros = (int) (superficie * 0.1f);
    } else {
      superficiePinos = (int) (superficie * 0.5f);
      superficieOmayeles = (int) (superficie * 0.3f);
      superficieCedros = (int) (superficie * 0.2f);
    }
    pinos = (superficiePinos / 10) * 8;
    omayeles = superficieOmayeles;
    cedros = (superficieCedros / 18) * 10;

    System.out.println("Se plantaran " + pinos + " pinos");
    System.out.println("Se plantaran " + omayeles + " omayeles");
    System.out.println("Se plantaran " + cedros + " cedros");
  }
}
