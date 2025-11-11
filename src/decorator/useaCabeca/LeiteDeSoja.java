package decorator.useaCabeca;

public class LeiteDeSoja extends Adicionais{
    Bebida bebida;
    public LeiteDeSoja(Bebida bebida){
        this.bebida = bebida;
    }
    public String getDescricao(){
        return bebida.getDescricao() + ", leite de soja";
    }
    public double custo(){
        return 1.5 + bebida.custo();
    }
}
