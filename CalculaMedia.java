import java.util.Scanner;

public class CalculaMedia {
  public static void main(String[] args) {
    double[] notas = new double[8];
    Scanner entrada = new Scanner( System.in);
    
    for(int x=0;x<8;x++){
      System.out.println("Digite a nota"+x+":");
      notas[x] = entrada.nextDouble();
    }
    //Cálculo médias bimestrais
    double bim1=(notas[0]+notas[1])/2;
    double bim2=(notas[2]+notas[3])/2;
    double bim3=(notas[4]+notas[5])/2;
    double bim4=(notas[6]+notas[7])/2;

    //Cálculo médias semestrais
    double sem1=(bim1+bim2)/2;
    double sem2=(bim1+bim2)/2;

    //Cálculo média final
    double mediaFinal=(sem1+sem2)/2;

    System.out.println("_______________________________");
    System.out.println("1º bimestre: %.1f%n"+bim1);
    System.out.println("2º bimestre: %.1f%n"+bim2);
    System.out.println("3º bimestre: %.1f%n"+bim3);
    System.out.println("4º bimestre: %.1f%n"+bim4);
    System.out.println("_______________________________");
    System.out.println("1º semestre: %.1f%n"+sem1);
    System.out.println("2º semestre: %.1f%n"+sem2);
    System.out.println("_______________________________");
    System.out.println("Média final: %.1f%n"+mediaFinal);
    System.out.println("_______________________________");
    entrada.close();
  }
}
