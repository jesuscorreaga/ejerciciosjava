package ciclos;

import java.util.Scanner;

public class for3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = 0, positivos = 0, negativos = 0, neutros = 0;

    for(int i = 1; i <= 20; i++){
      System.out.println("Ingrese números, el programa llevara la cuenta de cuantos son positivos, negativos y neutros");
      num = sc.nextInt();
      if(num > 0){
        positivos ++;
      } else if( num< 0){
        negativos ++;
      } else{
        neutros++;
      }
    }
    System.out.println("Hay " + positivos + " positivos, " + negativos + " negativos y " + neutros +" neutros");

  }
}
