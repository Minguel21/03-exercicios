package exercicio02;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        Paciente paciente = new Paciente();
        int frequenciaMaxima;
        double[] alvo;

        System.out.print("insira seu nome: ");
        paciente.nome = sc.next();

        System.out.println("insira sua idade: ");
        paciente.idade = sc.nextInt();

        frequenciaMaxima = paciente.frequenciaMaxima();
        alvo = paciente.frequenciaAlvo();

        System.out.println("Frequência máxima --> " + frequenciaMaxima);
        System.out.println("Alvo incial --> " + df.format(alvo[0]));
        System.out.println("Alvo final --> " + df.format(alvo[1]));
    }
}
