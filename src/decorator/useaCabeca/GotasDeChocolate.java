package decorator.useaCabeca;

public class GotasDeChocolate extends Adicionais{
    Bebida bebida;
    public GotasDeChocolate(Bebida bebida){
        this.bebida = bebida;
    }
    public String getDescricao() {
        return bebida.getDescricao() + ", gotas de chocolate";
    }

    public double custo() {
        return bebida.custo() + 0.75;
    }
}
