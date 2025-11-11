package state.maquinaBilhetes;

public interface EstadoMaquina {
    void insertirCredito();
    void emitirBilhete();
    void ejetarCredito();
}
