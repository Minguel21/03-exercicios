package exercicio02;

public class Paciente {

    String nome;
    int idade;
    double frequencia;

    public int frequenciaMaxima() {
        return 220 - idade;
    }

    public double[] frequenciaAlvo() {
        double[] alvo = new double[2];
        int frequencia = frequenciaMaxima();
        alvo[0] = frequencia * 0.5;
        alvo[1] = frequencia * 0.85;

        return alvo;
    }

}
