import java.util.Scanner;

public class ImparOuPar {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Vamos verificar se e par ou impar. Digite um numero:");
        int numeroDigitado = leitura.nextInt();
        int parOuImpar = numeroDigitado % 2; //Se o resto da divisao for 0, e par. Caso seja 1, e impar.

        if (parOuImpar == 0) {
            System.out.println("Numero Par");
        } else {
            System.out.println("Numero Impar");
        }
    }
}