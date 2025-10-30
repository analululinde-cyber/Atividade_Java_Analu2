import java.util.Scanner;
public class Questao4 {
    static Scanner entry = new Scanner (System.in);
    public static void main(String[] args) {

        System.out.println("Quanto você ganha por hora?: ");
        Double ganho = entry.nextDouble();

        System.out.println("Quantas horas você trabalha?: ");
        int horas = entry.nextInt();

        Double salario, imposto, inss, sindicato, salario2;

        salario = ganho * horas;
        imposto = salario * 0.11;
        inss = salario * 0.08;
        sindicato = salario * 0.05;
        salario2 = salario - (imposto + inss + sindicato);

        System.out.println("Salario bruto: R$" + salario);
        System.out.println("Quanto pagou ao INSS: R$" + inss);
        System.out.println("Quanto pagou ao sindicato: R$" + sindicato);
        System.out.println("Salário líquido: R$" + salario2);
    }
}
