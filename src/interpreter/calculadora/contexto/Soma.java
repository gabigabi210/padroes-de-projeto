package interpreter.calculadora.contexto;

import java.util.Map;

public class Soma implements Expressao{
    private Expressao esquerda, direita;
    public Soma(Expressao esquerda, Expressao direita){
        this.esquerda = esquerda;
        this.direita = direita;
    }
    @Override
    public int interpretar(Map<String, Integer> contexto) {
        return esquerda.interpretar(contexto) + direita.interpretar(contexto);
    }
}
