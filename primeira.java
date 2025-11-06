import java.util.Scanner;
public class primeira {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite seu salário");
        double salario = scanner.nextDouble();
        if (salario <= 280) {
            double aumento = salario * 0.20;
            double novoSalario = salario + aumento;
            System.out.println("seu salário era de: " + salario) ;
            System.out.println("seu aumento percentual é: " + (aumento/salario*100) + "%");
            System.out.println("seu aumento foi de: " + aumento);
            System.out.println("seu novo salário é: " + novoSalario);
        } else if (salario > 280 && salario <= 700) {
            double aumento = salario * 0.15;
            double novoSalario = salario + aumento;
            System.out.println("seu salário era de: " + salario);
            System.out.println("seu aumento percentual é de: " + (aumento/salario*100) + "%");
            System.out.println("seu aumento foi de: " + aumento);
            System.out.println("seu novo salário é: " + novoSalario);
        } else if (salario > 700 && salario <= 1500) {
            double aumento = salario * 0.10;
            double novoSalario = salario + aumento;
            System.out.println("seu salário era de: " + salario);
            System.out.println("seu aumento percentual é: " + (aumento/salario*100) + "%");
            System.out.println("seu aumento foi de: " + aumento);
            System.out.println("seu novo salário é: " + novoSalario);
        } else {
            double aumento = salario * 0.05;
            double novoSalario = salario + aumento;
            System.out.println("seu salário era de: " + salario);
            System.out.println("seu aumento percentual é: " + (aumento/salario*100) + "%");
            System.out.println("seu aumento foi de: " + aumento);
            System.out.println("seu novo salário é: " + novoSalario);
        }
        scanner.close();
    }         
}
