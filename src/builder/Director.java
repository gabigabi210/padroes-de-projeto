package builder;

public class Director {
    public Casa construir(ConstrutorCasa construtorCasa) {
        construtorCasa.construirEstrutura().construirParedes().construirTelhado();
        return construtorCasa.getResultado();
    }
}
