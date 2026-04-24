import java.util.Scanner;
import java.util.Random; 

public class JogoAdivinhacao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random gerador = new Random(); 

        int numeroSorteado = gerador.nextInt(100) + 1; 
        
        // TRUQUE DO WHILE: Iniciamos com 0 para garantir que o palpite seja 
        // diferente do número sorteado (que é de 1 a 100) logo no início.
        int palpite = 0; 
        int tentativas = 0; 

        System.out.println("=== JOGO DE ADIVINHAÇÃO (Versão While) ===");
        System.out.println("Já pensei em um número entre 1 e 100.");
        System.out.println("Será que você consegue adivinhar qual é?");

        // O Java verifica a regra ANTES de entrar no bloco
        while (palpite != numeroSorteado) {
            
            System.out.print("\nDigite o seu palpite: ");
            palpite = sc.nextInt();
            
            tentativas++; 

            if (palpite < numeroSorteado) {
                System.out.println("Dica: O número que eu pensei é MAIOR que " + palpite + ".");
            } else if (palpite > numeroSorteado) {
                System.out.println("Dica: O número que eu pensei é MENOR que " + palpite + ".");
            } else {
                System.out.println("🎉 PARABÉNS! Você acertou na mosca!");
                System.out.println("Você precisou de " + tentativas + " tentativas para vencer.");
            }
        } 

        sc.close();
    }
}