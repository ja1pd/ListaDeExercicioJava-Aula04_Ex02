// Nome:Joào Pedro Bastos Neves
// Matrícula: 1261948367
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int x;
        int y;
        int resto;

        System.out.print("Digite X: ");
        x = entrada.nextInt();

        
        System.out.print("Digite Y: ");
        y = entrada.nextInt();

        resto = x % y;

        System.out.print("O resto da divisão de " + x + " por " + y +" é: " + resto);

        
        entrada.close();
    }
}