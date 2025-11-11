package interpreter.calculadora.ox;

public class Main {
    public static void main(String[] args) {
        Expressao expressao = new Soma(
                new Numero(1),
                new Soma(new Numero(2), new Numero(3))
        );

        Expressao expressao1 = new Soma(
                new Numero(3),
                new Soma(new Numero(1), new Numero(7))
        );

        Expressao expressao2 = new Subtracao(
                new Soma(
                        new Numero(4), new Numero(5)
                ),
                new Soma(new Numero(2), new Numero(3))
        );

        Expressao expressao3 = new Multiplicacao(
                new Subtracao(new Numero(7), new Numero(2)),
                new Soma(new Numero(3), new Numero(1))
        );

        Expressao expressao4 = new Subtracao(
                new Soma(
                        new Divisao(new Numero(8), new Numero(2)),
                        new Multiplicacao(
                                new Numero(3),
                                new Soma(new Numero(2), new Numero(1)))
                ),
                new Numero(4)
        );
        int resultado = expressao4.interpretar();
        System.out.println(resultado);
    }
}
