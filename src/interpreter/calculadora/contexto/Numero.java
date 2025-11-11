package interpreter.calculadora.contexto;

import java.util.Map;

public class Numero implements Expressao{
    private int valor;
    public Numero(int valor) {
        this.valor = valor;
    }

    @Override
    public int interpretar(Map<String, Integer> contexto){
        return valor;
    }
}
