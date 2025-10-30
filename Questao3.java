import java.util.Scanner;
public class Questao3 {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        
        System.out.println("Quanto você ganha por hora?: ");
        Double ganho = scanner.nextDouble();

        System.out.println("Quantas horas você trabalha?: ");
        int horas = scanner.nextInt();

        Double salario = ganho * horas;

        System.out.println("Seu salário é R$" + salario);

    }
}
