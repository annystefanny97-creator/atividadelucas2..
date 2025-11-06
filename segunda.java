import java.util.Scanner;
import java.text.DecimalFormat;

public class segunda {

    public static void main (String[] args) {

        Scanner entrada = new Scanner(System.in);
        // Usado para formatar a saída de moeda com duas casas decimais
        DecimalFormat df = new DecimalFormat("#,##0.00");

        System.out.println("--- Calculadora de Reajuste Salarial ---");
        System.out.print("Informe o salário atual do colaborador (R$): ");
        Double salarioAtual = entrada.nextDouble();

        Double percentualAumento = 0.0;
        Double valorAumento;
        Double novoSalario;

        if (salarioAtual <= 280.00) {

            percentualAumento = 0.20;
        } else if (salarioAtual <= 700.00) {
           
            percentualAumento = 0.15;
        } else if (salarioAtual <= 1500.00) {
            
            percentualAumento = 0.10;
        } else {
             percentualAumento = 0.05;
        }

    
        valorAumento = salarioAtual * percentualAumento;
        
        
        novoSalario = salarioAtual + valorAumento;

        
        System.out.println("\n--- Relatório de Aumento ---");
        System.out.println("Salário antes do reajuste: R$ " + df.format(salarioAtual));
        System.out.println("Percentual de aumento aplicado: " + (int)(percentualAumento * 100) + "%");
        System.out.println("O valor do aumento: R$ " + df.format(valorAumento));
        System.out.println("O novo salário, após o aumento: R$ " + df.format(novoSalario));
        System.out.println("----------------------------------");

        entrada.close();
    }
}