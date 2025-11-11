package bridge;

abstract class Forma {
    protected Cor cor;
    public Forma(Cor cor){
        this.cor = cor;
    }
    public abstract void desenhar();
}

class Circulo extends Forma {
    public Circulo(Cor cor){
        super(cor);
    }
    @Override
    public void desenhar() {
        System.out.println("Forma: Círculo. ");
        cor.aplicarCor();
    }
}

class Quadrado extends Forma {
    public Quadrado(Cor cor){
        super(cor);
    }
    @Override
    public void desenhar() {
        System.out.println("Forma: Quadradoo. ");
        cor.aplicarCor();
    }
}
