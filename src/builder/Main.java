package builder;

public class Main {
    public static void main(String[] args) {
        ConstrutorMadeira construtor = new ConstrutorMadeira();

        Casa casaSimples = construtor.construirEstrutura().construirParedes().construirTelhado().getResultado();
        System.out.println(casaSimples);

        Director mestreDeObras = new Director();
        Casa casaDirector =  mestreDeObras.construir(construtor);
        System.out.println(casaDirector);

    }
}
