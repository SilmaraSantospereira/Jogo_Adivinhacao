import java.util.Scanner;
import java.util.Random; // <-- A nossa nova ferramenta de sorteio!

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random gerador = new Random(); // Ligando a máquina de sorteio

        // Sorteia um número entre 1 e 100
        // O nextInt(100) sorteia de 0 a 99. Somamos + 1 para ficar de 1 a 100.
        int numeroSorteado = gerador.nextInt(100) + 1; 
        
        int palpite;
        int tentativas = 0; // O nosso contador começando do zero

        System.out.println("=== JOGO DE ADIVINHAÇÃO ===");
        System.out.println("Já pensei em um número entre 1 e 100.");
        System.out.println("Será que você consegue adivinhar qual é?");

        // O famoso do-while em ação: "Faça o jogo rodar enquanto o palpite for errado"
        do {
            System.out.print("\nDigite o seu palpite: ");
            palpite = sc.nextInt();
            
            tentativas++; // Soma +1 a cada palpite que você der

            if (palpite < numeroSorteado) {
                System.out.println("Dica: O número que eu pensei é MAIOR que " + palpite + ".");
            } else if (palpite > numeroSorteado) {
                System.out.println("Dica: O número que eu pensei é MENOR que " + palpite + ".");
            } else {
                // Se não é menor nem maior, só pode ter acertado!
                System.out.println("🎉 PARABÉNS! Você acertou na mosca!");
                System.out.println("Você precisou de " + tentativas + " tentativas para vencer.");
            }

        } while (palpite != numeroSorteado); // Condição para o jogo continuar

        sc.close();
    }
}