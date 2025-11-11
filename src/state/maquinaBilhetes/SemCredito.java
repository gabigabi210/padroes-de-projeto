package state.maquinaBilhetes;

public class SemCredito implements EstadoMaquina{
    private MaquinaBilhetes maquina;
    public SemCredito(MaquinaBilhetes m){
        this.maquina = m;
    }
    @Override
    public void insertirCredito() {
        System.out.println("Crédito inserido!");
        maquina.setEstados(maquina.getComCredito());
    }

    @Override
    public void emitirBilhete() {
        System.out.println("Primeiro insira o crédito!");
    }

    @Override
    public void ejetarCredito() {
        System.out.println("Nenhum crédito para ejetar!");
    }
}
