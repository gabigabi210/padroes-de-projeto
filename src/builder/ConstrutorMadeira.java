package builder;

public class ConstrutorMadeira implements ConstrutorCasa{
    private Casa casa;
    public ConstrutorMadeira(){
        this.casa = new Casa();
    }

    @Override
    public ConstrutorCasa construirEstrutura() {
        casa.setEstrutura("Estrutura de madeira");
        return this;
    }

    @Override
    public ConstrutorCasa construirTelhado() {
        casa.setTelhado("Telhado de madeira");
        return this;
    }

    @Override
    public ConstrutorCasa construirParedes() {
        casa.setParedes("Paredes de paineis pré-fabricados");
        return this;
    }

    @Override
    public Casa getResultado() {
        Casa casaFinalizada = this.casa;
        this.casa = new Casa();
        return casaFinalizada;
    }
}
