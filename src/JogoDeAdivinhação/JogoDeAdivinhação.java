package JogoDeAdivinhação;

import java.util.Random;
import java.util.Scanner;

public class JogoDeAdivinhação {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto, tentativas, palpite, resposta;
        String nome;
        boolean acertou;

        numeroSecreto = random.nextInt(100) + 1;
        tentativas = 0;
        acertou = false;

        System.out.println("Realmente deseja iniciar a partida? (1) Sim (2) Não");
        resposta = ler.nextInt();
        ler.nextLine(); // limpa o buffer

        if (resposta == 2) {
            System.out.println("Jogo encerrado.");
            return;
        }

        System.out.println("Digite seu nome:");
        nome = ler.nextLine();

        System.out.println("Bem-vindo ao jogo de adivinhação, " + nome + "!");
        System.out.println("Estou pensando em um número entre 1 e 100...");

        while (!acertou) {
            System.out.print("Digite sua tentativa: ");
            palpite = ler.nextInt();
            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("O número é maior!");
            } else if (palpite > numeroSecreto) {
                System.out.println("O número é menor!");
            } else {
                acertou = true;
                System.out.println("Parabéns, " + nome + "! Você acertou em " + tentativas + " tentativas.");
            }
        }
    }
}
