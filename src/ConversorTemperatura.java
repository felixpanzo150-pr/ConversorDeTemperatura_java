import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double temperaturaConvertida;


        System.out.println("=== Conversor de Temperatura ===");
        System.out.println("Escolha a conversão:");
        System.out.println("1 - Celsius para Fahrnheit");
        System.out.println("2 - Fahrnheit para Celsius");
        System.out.print("Digite a opcao (1 ou 2 ): ");
        int opcao = scanner.nextInt();

        if(opcao ==1) {
            System.out.print("Digite a temperatura em Celsius: ");
            double celsius = scanner.nextDouble();
            temperaturaConvertida = (celsius *9/5) + 32;
            System.out.printf("Resultado: %.2f ºF\n", temperaturaConvertida);
        } else if(opcao == 2){
            System.out.print("Digite a temperatura em Fahrenheit: ");
            double fahrenheit = scanner.nextDouble();
            temperaturaConvertida = (fahrenheit - 32) * 5 / 9;
            System.out.printf("Resultado: %.2f ºC\n", temperaturaConvertida);
        } else {
            System.out.println("Opcao inválida.");
        }
        scanner.close();
    }
}
