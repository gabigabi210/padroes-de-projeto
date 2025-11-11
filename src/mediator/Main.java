package mediator;

public class Main {
    public static void main(String[] args) {
        TorreControleConcreta torre = new TorreControleConcreta();

        Aviao aviao1 = new Aviao("Voo 312");
        Aviao aviao2 = new Aviao("Voo 024");
        Aviao aviao3 = new Aviao("Voo 928");
        aviao1.setMediator(torre);
        aviao2.setMediator(torre);
        aviao3.setMediator(torre);

        torre.adicionarAeronave(aviao1);
        torre.adicionarAeronave(aviao2);
        torre.adicionarAeronave(aviao3);
        System.out.println("--- Inicio ---");
        aviao1.pedirPermissao();
        System.out.println("Outro tenta");
        aviao2.pedirPermissao();
        System.out.println("Outro tenta");
        aviao3.pedirPermissao();
    }
}
