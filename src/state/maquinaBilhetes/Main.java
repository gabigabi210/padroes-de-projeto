package state.maquinaBilhetes;

public class Main {
    public static void main(String[] args) {
        MaquinaBilhetes maquinaBilhetes = new MaquinaBilhetes();
        maquinaBilhetes.emitirBilhete();
        maquinaBilhetes.inserirCredito();
        maquinaBilhetes.emitirBilhete();
        maquinaBilhetes.emitirBilhete();
        maquinaBilhetes.inserirCredito();
        maquinaBilhetes.emitirBilhete();
        maquinaBilhetes.ejetarCredito();
        maquinaBilhetes.inserirCredito();
        maquinaBilhetes.ejetarCredito();
    }
}
