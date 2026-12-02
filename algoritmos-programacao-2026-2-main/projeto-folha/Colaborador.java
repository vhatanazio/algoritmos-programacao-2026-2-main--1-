
//  Classe base (superclasse)

public class Colaborador {

    public static final double SALARIO_BASE = 2000.00;

    private String matricula;
    private String nome;
    private double salarioBase;

    public Colaborador(String matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = SALARIO_BASE;
    }


    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            System.out.println("Matricula nao pode ficar em branco. Valor mantido.");
            return;
        }
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome nao pode ficar em branco. Valor mantido.");
            return;
        }
        this.nome = nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 0) {
            System.out.println("Salario base nao pode ser negativo. Valor mantido.");
            return;
        }
        this.salarioBase = salarioBase;
    }

    public String getTipo() {
        return "Colaborador";
    }

    public double calcularSalarioFinal() {
        return salarioBase;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + getTipo());
        System.out.println("Matricula: " + matricula);
        System.out.printf("Salario Base: R$ %,.2f%n", salarioBase);
        System.out.printf("Salario Final: R$ %,.2f%n", calcularSalarioFinal());
    }
}
