package exercicio03;

import java.text.DecimalFormat;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat();
        Professor professor = new Professor();

        System.out.println("Insira seu nome --> ");
        professor.nome = sc.next();
        System.out.println("Total de aulas semanais: ");
        professor.totalDeAulas = sc.nextInt();
        System.out.println("Valor da aula: R$ ");
        professor.valorHoraAula = sc.nextDouble();

        System.out.println("Salário bruto R$ " + professor.calcularSalarioBruto());
        System.out.println("Salário base R$ " + professor.salarioBase());
        System.out.println("hora atividade R$ " + professor.adicionalHoraAtividade());
        System.out.println("descanso semanal R$ " + professor.descansoSemanal());


    }
}
