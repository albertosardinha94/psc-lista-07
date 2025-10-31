import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvestigacaoCrime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

            List<String> perguntas = List.of(
            "Telefonou para a vítima?",
            "Esteve no local do crime?",
            "Mora perto da vítima?",
            "Devia para a vítima?",
            "Já trabalhou com a vítima?"
        );

        
        List<String> respostas = new ArrayList<>();

        System.out.println("Responda com 'Sim' ou 'Não':\n");

        
        for (String pergunta : perguntas) {
            System.out.print(pergunta + " ");
            String resposta = scanner.nextLine().trim().toLowerCase();
            respostas.add(resposta);
        }

        
        int contagemSim = 0;
        for (String resposta : respostas) {
            if (resposta.equals("sim")) {
                contagemSim++;
            }
        }

        
        String classificacao;
        if (contagemSim == 2) {
            classificacao = "Suspeita";
        } else if (contagemSim == 3 || contagemSim == 4) {
            classificacao = "Cúmplice";
        } else if (contagemSim == 5) {
            classificacao = "Assassino";
        } else {
            classificacao = "Inocente";
        }

        System.out.println("\nClassificação: " + classificacao);

        scanner.close();
    }
}
