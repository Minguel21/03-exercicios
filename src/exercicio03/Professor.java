package exercicio03;

public class Professor {

    String nome;


    int totalDeAulas;
    double valorHoraAula;


    public double salarioBase(){
        return totalDeAulas * 4.5 * valorHoraAula;
    }

    public double adicionalHoraAtividade() {
        return salarioBase() * 0.05 ;
    }

    public double descansoSemanal() {
        return (salarioBase() + adicionalHoraAtividade()) / 6;
    }

    public double calcularSalarioBruto() {
        return salarioBase() + adicionalHoraAtividade() + descansoSemanal();
    }

}
