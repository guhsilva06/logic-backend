import java.util.Scanner;

public class Fatorial {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Vamos calcular a fatorial de:");
        int numeroFator = leitura.nextInt();

        for (int i = numeroFator; i > 0 ; i--) {
            int resultado = numeroFator * i;
            String mensagem = String.format("%d x %d = %d", numeroFator, i, resultado);
            System.out.println(mensagem);
        }
    }
}
