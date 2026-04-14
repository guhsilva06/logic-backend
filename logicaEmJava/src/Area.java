import java.util.Scanner;

public class Area {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        boolean escolhaValida = false;

        while (!escolhaValida) {
            System.out.println("Digite 1 para calcular area do quadrado ou 2 para area do circulo");
            int escolhaUsuario = leitura.nextInt();

            if (escolhaUsuario == 1) {
                System.out.println("Me diga qual o tamanho de um dos lados do quadrado?");
                double ladoQuadrado = leitura.nextDouble();
                double areaQuadrado = ladoQuadrado * ladoQuadrado;
                String mensagemQuadrado = String.format("A area do quadrado (Lado * Lado) = %.1f", areaQuadrado);
                System.out.println(mensagemQuadrado);
                escolhaValida = true; // sai do loop

            } else if (escolhaUsuario == 2) {
                System.out.println("Me diga qual o raio do Circulo?");
                double raioCirculo = leitura.nextDouble();
                double areaCirculo = 3.14 * (raioCirculo * raioCirculo);
                String mensagemCirculo = String.format("A area do cirulo (π · r²) = %.2f", areaCirculo);
                System.out.println(mensagemCirculo);

                escolhaValida = true;
            } else {
                System.out.println("Opcao Invalida! tente novamente.");
            }
        }
    }
}