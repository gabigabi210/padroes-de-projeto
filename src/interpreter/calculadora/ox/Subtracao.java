package interpreter.calculadora.ox;
// NonTerminalExpression

public class Subtracao implements Expressao {
    private Expressao esq, dir;
    public Subtracao (Expressao esq, Expressao dir){
        this.esq = esq;
        this.dir = dir;
    }

    @Override
    public int interpretar() {
        return esq.interpretar() - dir.interpretar();
    }
}
