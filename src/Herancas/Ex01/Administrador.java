package Herancas.Ex01;

public class Administrador extends Empregado{
    private double ajudaDeCusto;

    @Override
    public double calcularSalario() {
        return super.calcularSalario();
    }

    public double calcularSalarioAdmin(){
        double salarioAdm = this.calcularSalario() + this.ajudaDeCusto;
        return salarioAdm;
    }
}
