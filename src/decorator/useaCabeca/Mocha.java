package decorator.useaCabeca;

public class Mocha extends Adicionais {
    Bebida bebida;
    public Mocha(Bebida bebida) {
        this.bebida = bebida;
    }
    public String getDescricao() {
        return bebida.getDescricao() + ", Mocha";
    }
    public double custo() {
        return 0.5 + bebida.custo();
    }
}
