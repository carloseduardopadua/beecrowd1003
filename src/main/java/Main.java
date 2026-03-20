
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        //Variáveis
        int A, B, X;

        //Entrada
        A = Integer.parseInt(sc.nextLine());
        B = Integer.parseInt(sc.nextLine());

        //Processamento
        X = A + B;
        //Saída
        System.out.println("X = " + X);
    }
}
