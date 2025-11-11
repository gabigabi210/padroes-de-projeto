package mediator;

public interface Aeronave {
    void setMediator(TorreControle mediator);
    void pedirPermissao();
    void receberInstrucao(String instrucao);
}

class Aviao implements Aeronave {
    private TorreControle torreControle;
    public String nome;

    public Aviao(String nome){
        this.nome = nome;
    }

    @Override
    public void setMediator(TorreControle mediator) {
        this.torreControle = mediator;
    }

    @Override
    public void pedirPermissao() {
        System.out.println(nome + ": Solicito permissão para pousar.");
        torreControle.notificar(this, "pedir_pouso");
    }

    @Override
    public void receberInstrucao(String instrucao) {
        System.out.println(nome + ": Recebi instrução: " + instrucao);
    }
}