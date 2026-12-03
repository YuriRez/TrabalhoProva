package questao8;

import questao8.Aluno;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AppNotas {
    public static double lerNota(Scanner sc, String mensagem) {
        double nota = -1;
        boolean valida = false;

        while (!valida) {
            System.out.printf("%s", mensagem);
            try {
                nota = sc.nextDouble();
                if (nota < 0 || nota > 10) {
                    System.out.printf("Nota inválida! Digite um valor entre 0 e 10.\n");
                } else {
                    valida = true;
                }
            } catch (InputMismatchException e) {
                System.out.printf("Entrada inválida! Use números com vírgula (ex: 6,9).\n");
                sc.next(); // descarta o valor digitado incorretamente
            }
        }
        return nota;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno[] alunos = new Aluno[3];

        for (int i = 0; i < alunos.length; i++) {
            System.out.printf("--- Aluno %d ---\n", i + 1);

            System.out.printf("Nome: ");
            String nome = sc.nextLine();

            double n1 = lerNota(sc, "Nota 1: ");
            double n2 = lerNota(sc, "Nota 2: ");
            double n3 = lerNota(sc, "Nota 3: ");
            sc.nextLine(); // consome a quebra de linha restante

            alunos[i] = new Aluno(nome, n1, n2, n3);
        }

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        System.out.printf("\n===== Resultados =====\n");
        for (int i = 0; i < alunos.length; i++) {
            System.out.printf("%s\n", alunos[i].toString());

            String situacao = alunos[i].obterSituacao();
            if (situacao.equals("aprovado")) {
                aprovados++;
            } else if (situacao.equals("em recuperação")) {
                recuperacao++;
            } else {
                reprovados++;
            }
        }

        System.out.printf("Aprovados: %d\n", aprovados);
        System.out.printf("Em recuperação: %d\n", recuperacao);
        System.out.printf("Reprovados: %d\n", reprovados);

        sc.close();
    }
}