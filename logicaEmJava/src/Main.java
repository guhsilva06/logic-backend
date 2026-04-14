import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite 1 numero");
        int numeroDigitado = leitura.nextInt();
        System.out.println(numeroDigitado);

        if (numeroDigitado >= 0) {
            System.out.println("O numero " + numeroDigitado + " e positivo!");
        } else {
            System.out.println("O numero " + numeroDigitado + " e negativo!");
        }
    }
}
