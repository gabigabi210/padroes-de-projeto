package interpreter.calculadora.contexto;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Expressao expressao = new Soma(new Variavel("x"), new Numero(2));
        Map<String, Integer> contexto = new HashMap<>();
        contexto.put("x", 5);
        System.out.println("Com x=5: " + expressao.interpretar(contexto));

        contexto.put("x", 10);
        System.out.println("Com x=10: " + expressao.interpretar(contexto));
    }
}
