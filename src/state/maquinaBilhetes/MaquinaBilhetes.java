package state.maquinaBilhetes;

public class MaquinaBilhetes {
    private EstadoMaquina semCredito;
    private EstadoMaquina comCredito;
    private EstadoMaquina bilheteEmitido;

    private EstadoMaquina estadoAtual;

    public MaquinaBilhetes(){
        semCredito = new SemCredito(this);
        comCredito = new ComCredito(this);
        bilheteEmitido = new BilheteEmitido(this);
        estadoAtual = semCredito; //estado inicial
    }
    //metodos para mudar de estado
    public void setEstados(EstadoMaquina estado) {
        this.estadoAtual = estado;
    }
    public EstadoMaquina getSemCredito(){
        return semCredito;
    }
    public EstadoMaquina getComCredito(){
        return comCredito;
    }
    public EstadoMaquina getBilheteEmitido(){
        return bilheteEmitido;
    }

    public void inserirCredito(){
        estadoAtual.insertirCredito();
    }
    public void emitirBilhete(){
        estadoAtual.emitirBilhete();
    }
    public void ejetarCredito(){
        estadoAtual.ejetarCredito();
    }
}
