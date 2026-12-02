
//  Subclasse: colaborador comissionado

public class ColaboradorComissionado extends Colaborador {

    private double valorVendas;
    private double percentualComissao;

    public ColaboradorComissionado(String matricula, String nome,
                                   double valorVendas, double percentualComissao) {
        super(matricula, nome);
        setValorVendas(valorVendas);
        setPercentualComissao(percentualComissao);
    }


    public double getValorVendas() {
        return valorVendas;
    }

    public void setValorVendas(double valorVendas) {
        if (valorVendas < 0) {
            System.out.println("Valor de vendas nao pode ser negativo. Gravado zero.");
            this.valorVendas = 0;
            return;
        }
        this.valorVendas = valorVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        if (percentualComissao < 0 || percentualComissao > 100) {
            System.out.println("Percentual deve ficar entre 0 e 100. Gravado zero.");
            this.percentualComissao = 0;
            return;
        }
        this.percentualComissao = percentualComissao;
    }

    @Override
    public String getTipo() {
        return "Comissionado";
    }

    public double calcularComissao() {
        return valorVendas * percentualComissao / 100;
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Matricula: " + getMatricula());
        System.out.printf("Salario Base: R$ %,.2f%n", getSalarioBase());
        System.out.printf("Comissao: R$ %,.2f%n", calcularComissao());
        System.out.printf("Salario Final: R$ %,.2f%n", calcularSalarioFinal());
    }
}
