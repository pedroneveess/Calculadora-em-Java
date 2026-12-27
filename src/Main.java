import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Digite o valor do primeiro numero: ");
            Double numero1 = sc.nextDouble();
            System.out.print("Digite o valor do segundo numero: ");
            Double numero2 = sc.nextDouble();
            System.out.print("Digite a operação matematica desejada(+, -, *, /): ");
            String operadorMatematico = sc.next();

            Double resultado;
            switch (operadorMatematico){
                case "+" -> {
                    System.out.println("Adição");
                    resultado = numero1 + numero2;
                }
                case "-" -> {
                    System.out.println("Subtração");
                    resultado = numero1 - numero2;
                }
                case "*" -> {
                    System.out.println("Multiplicação");
                    resultado = (numero1 * numero2);
                }
                case "/" -> {
                    System.out.println("Divisão");
                    resultado = numero1 / numero2;
                }
                default -> {
                    System.out.println("Opção invalida");
                    return;
                }
            }

            System.out.println("Resultado da " + operadorMatematico + " dos numeros " + numero1 + " e " + numero2 + " é "+ resultado);
        } catch (Exception e){
            System.out.println("Erro");
        }







    }
}