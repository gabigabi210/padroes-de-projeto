package builder;

public interface ConstrutorCasa {
    ConstrutorCasa construirEstrutura();
    ConstrutorCasa construirTelhado();
    ConstrutorCasa construirParedes();
    Casa getResultado();
}
