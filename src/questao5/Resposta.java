package questao5;

import java.util.Scanner;

public class Resposta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Informe a quantidade de silos: ");
        int qtd = sc.nextInt();

        if (qtd <= 0) {
            System.out.printf("Erro: a quantidade de silos deve ser maior que zero.\n");
            sc.close();
            return;
        }

        double soma = 0;
        double maior = 0;
        int alerta = 0;

        for (int i = 1; i <= qtd; i++) {
            System.out.printf("Temperatura do silo %d (°C): ", i);
            double temp = sc.nextDouble();

            soma += temp;
            if (i == 1 || temp > maior) {
                maior = temp;
            }
            if (temp > 30) {
                alerta++;
            }
        }

        double media = soma / qtd;

        System.out.printf("Temperatura média: %.2f°C\n", media);
        System.out.printf("Silos em alerta (acima de 30°C): %d\n", alerta);
        System.out.printf("Maior temperatura registrada: %.2f°C\n", maior);

        sc.close();
    }
}