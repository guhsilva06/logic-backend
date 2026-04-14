import java.util.Scanner;

public class MaiorOuMenor {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite 1 numero Inteiro:");
        int numeroUm = leitura.nextInt();

        System.out.println("Digite mais 1 numero Inteiro");
        int numeroDois = leitura.nextInt();

        if (numeroUm == numeroDois) {
            System.out.println("Os dois numeros sao iguais");
        } else if (numeroUm > numeroDois) {
            System.out.println("O numero 1 (" + numeroUm + ") e maior que o numero 2 (" + numeroDois + ")");
        } else {
            System.out.println("O numero 1 (" + numeroUm + ") e menor que o numero 2 (" + numeroDois + ")");
        }
    }
}