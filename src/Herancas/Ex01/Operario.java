package Herancas.Ex01;

public class Operario extends Empregado {
    private double valorProducao;
    private double comissao = valorProducao / 100;

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + (valorProducao * comissao/100);
    }

    public double getValorProducao() {
        return valorProducao;
    }

    public void setValorProducao(double valorProducao) {
        this.valorProducao = valorProducao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    public Operario(String nome, String endereco, String telefone, double valorProducao, double comissao) {
        super(nome, endereco, telefone);
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Operario(double valorProducao, double comissao) {
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Operario(String nome, String endereco, String telefone, int codigoSetor, double salarioBase, double imposto, double valorProducao, double comissao) {
        super(nome, endereco, telefone, codigoSetor, salarioBase, imposto);
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Operario(int codigoSetor, double salarioBase, double imposto, double valorProducao, double comissao) {
        super(codigoSetor, salarioBase, imposto);
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }
}
