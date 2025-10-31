import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();

        
        while (true) {
            System.out.print("Digite uma nota (-1 para encerrar): ");
            double valor = sc.nextDouble();

            if (valor == -1) {
                break; // 
            }

            notas.add(valor);
        }

       
        if (notas.isEmpty()) {
            System.out.println("\nNenhuma nota foi informada. Encerrando o programa.");
        } else {
            System.out.println("\n--- RESULTADOS ---");

            
            System.out.println("Quantidade de valores lidos: " + notas.size());

            System.out.print("Valores informados: ");
            for (double n : notas) {
                System.out.print(n + " ");
            }
            System.out.println();

            
            System.out.println("\nValores na ordem inversa:");
            ArrayList<Double> inverso = new ArrayList<>(notas);
            Collections.reverse(inverso);
            for (double n : inverso) {
                System.out.println(n);
            }

            double soma = 0;
            for (double n : notas) {
                soma += n;
            }
            double media = soma / notas.size();

            System.out.println("\nSoma dos valores: " + soma);
            System.out.printf("Média dos valores: %.2f\n", media);

            
            int acimaMedia = 0;
            for (double n : notas) {
                if (n > media) {
                    acimaMedia++;
                }
            }
            System.out.println("Quantidade de valores acima da média: " + acimaMedia);

            
            int abaixoSete = 0;
            for (double n : notas) {
                if (n < 7) {
                    abaixoSete++;
                }
            }
            System.out.println("Quantidade de valores abaixo de sete: " + abaixoSete);

           
            System.out.println("\nPrograma encerrado. Obrigado por utilizar!");
        }

        sc.close();
    }
}
