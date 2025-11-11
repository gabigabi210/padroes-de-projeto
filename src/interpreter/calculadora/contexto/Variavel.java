package interpreter.calculadora.contexto;

import java.util.Map;

public class Variavel implements Expressao{
    private String nome;
    public Variavel(String nome){
        this.nome = nome;
    }
    @Override
    public int interpretar(Map<String, Integer> contexto) {
        return contexto.get(nome);//busca valor pelo nome da variavel
    }
}
