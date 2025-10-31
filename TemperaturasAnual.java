import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TemperaturasAnual {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Double> temperaturas = new ArrayList<>();
        String[] meses = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };

        
        for (int i = 0; i < 12; i++) {
            System.out.print("Digite a temperatura média de " + meses[i] + ": ");
            double temp = scanner.nextDouble();
            temperaturas.add(temp);
        }

        double soma = 0;
        for (double t : temperaturas) {
            soma += t;
        }
        double mediaAnual = soma / 12;

        System.out.printf("\nMédia anual das temperaturas: %.2f°C\n", mediaAnual);
        System.out.println("\nMeses com temperatura acima da média anual:");

            for (int i = 0; i < 12; i++) {
            if (temperaturas.get(i) > mediaAnual) {
                System.out.printf("%d - %s: %.2f°C\n", i + 1, meses[i], temperaturas.get(i));
            }
        }

        scanner.close();
    }
}
