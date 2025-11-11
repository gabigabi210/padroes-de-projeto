package interpreter.calculadora.contexto;

import java.util.Map;

public interface Expressao {
    int interpretar(Map<String, Integer> contexto);
}
