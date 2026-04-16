package Herancas.Ex01;

public class Programa01 {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.setNome("Gustavo Muniz");
        p1.setTelefone("11 999999900");
        p1.setEndereco("Rua Bela Vista 767");


        Fornecedor f1 = new Fornecedor();
        f1.setNome(p1.getNome());
        f1.setEndereco(p1.getEndereco());
        f1.setTelefone(p1.getTelefone());
        f1.setValorCredito(3000.0);
        f1.setValorDivida(700.0);
        f1.obterSaldo();

        Empregado e1 = new Empregado();
        e1.setNome("Lucas Rocha");
        e1.setEndereco("Morato");
        e1.setTelefone("11 910864904");
        e1.setCodigoSetor(1);
        e1.setSalarioBase(4000.0);
        e1.setImposto(12);

        System.out.println("Nome " + e1.getNome());
        System.out.println("Salário " + e1.calcularSalario());

        System.out.println("Olá " + f1.getNome() + "\nSeu saldo é de: " + f1.obterSaldo());
    }
}
