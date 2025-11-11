package state.maquinaBilhetes;

public class BilheteEmitido implements EstadoMaquina{
    private MaquinaBilhetes maquina;
    public BilheteEmitido(MaquinaBilhetes m){
        this.maquina = m;
    }

    @Override
    public void insertirCredito() {
        System.out.println("Retire o bilhete antes de inserir o crédito");
    }

    @Override
    public void emitirBilhete() {
        System.out.println("Bilhete já foi emitido");
        maquina.setEstados(maquina.getSemCredito());
    }

    @Override
    public void ejetarCredito() {
        System.out.println("Nenhum crédito para ejetar");
    }
}
