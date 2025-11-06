import java.util.Scanner;

public class terceira {

    public static void main (String[] args) {

        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Numero de litros vendidos: ");
        Double litros = entrada.nextDouble();

       
        entrada.nextLine(); 

        System.out.println("Qual o combustivel? A-Alcool, G-Gasolina: ");
        
        String tipoCombustivel = entrada.nextLine().toUpperCase(); 

        Double precoLitro;
        Double percentualDesconto;
        if (tipoCombustivel.equals("A")) {
        
            precoLitro = 1.90; 
            
            if (litros <= 25) {
            
                percentualDesconto = 0.035; 
            } else {  
                percentualDesconto = 0.053; 
            }
            
        } else if (tipoCombustivel.equals("G")) {
        
            precoLitro = 2.50; 
            
            if (litros <= 35) {
               
                percentualDesconto = 0.04;
            } else {
                
                percentualDesconto = 0.06;
            }
            
        } else {
            
            System.out.println("Tipo de combustivel invalido.");
            entrada.close();
            return;
        }

       
        Double valorBruto = precoLitro * litros;
        
       
        Double fatorPagamento = 1.0 - percentualDesconto;
        
       
        Double valorFinal = valorBruto * fatorPagamento;

       
        System.out.println("----------------------------------");
        System.out.printf("Combustivel: %s\n", tipoCombustivel.equals("A") ? "Alcool" : "Gasolina");
        System.out.printf("Litros: %.2f\n", litros);
        System.out.printf("Desconto: %.1f%%\n", percentualDesconto * 100);
        System.out.printf("VALOR A SER PAGO: R$ %.2f\n", valorFinal);
        
        entrada.close();
    }
}