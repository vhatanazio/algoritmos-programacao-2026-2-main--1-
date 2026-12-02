
//  Subclasse: colaborador padrao

public class ColaboradorPadrao extends Colaborador {

    public ColaboradorPadrao(String matricula, String nome) {
        super(matricula, nome);
    }

    @Override
    public String getTipo() {
        return "Padrao";
    }

}
