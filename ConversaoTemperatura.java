import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        Scanner entrada= new Scanner( System.in);

        System.out.print("Digite a temperatura em graus celcius:");
        Double c= entrada.nextDouble();
        Double f= (c*9/5)+32;
        Double k= c+273.15;
        System.out.println("Temperatura em celcius:"+c);
        System.out.println("Temperatura em fahrenheit:"+f);
        System.out.println("Temperatura em kelvin:"+k);
        
        entrada.close();
    }   
}
