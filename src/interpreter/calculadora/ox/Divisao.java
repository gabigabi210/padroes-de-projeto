package interpreter.calculadora.ox;
// NonTerminalExpression

public class Divisao implements Expressao {
    private Expressao esquerda, direita;
    public Divisao(Expressao esquerda, Expressao direita){
        this.esquerda = esquerda;
        this.direita = direita;
    }
    @Override
    public int interpretar() {
        return esquerda.interpretar() / direita.interpretar();
    }
}
