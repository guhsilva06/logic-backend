import java.util.Scanner;

public class Tabuada {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Bem vindo a Tabuada! Qual numero gostaria de calcular?");
        int numeroMultiplicado = leitura.nextInt();

        for (int multiplicador = 1; multiplicador <= 10; multiplicador++) {
            int resultado = numeroMultiplicado * multiplicador;
            String mensagem = String.format("%d x %d = %d", numeroMultiplicado, multiplicador, resultado);
            System.out.println(mensagem);
        }
    }
}
