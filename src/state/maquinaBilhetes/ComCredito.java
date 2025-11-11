package state.maquinaBilhetes;

public class ComCredito implements EstadoMaquina{
    private MaquinaBilhetes maquina;
    public ComCredito(MaquinaBilhetes m){
        this.maquina = m;
    }

    @Override
    public void insertirCredito() {
        System.out.println("Crédito já inserido!");
    }

    @Override
    public void emitirBilhete() {
        System.out.println("Bilhete emitido!");
        maquina.setEstados(maquina.getBilheteEmitido());
    }

    @Override
    public void ejetarCredito() {
        System.out.println("Crédito devolvido!");
        maquina.setEstados(maquina.getSemCredito());
    }
}
