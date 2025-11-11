package bridge;

public interface Cor {
    void aplicarCor();
}

class Vermelho implements Cor {
    @Override
    public void aplicarCor() {
        System.out.println("Aplicando a cor: vermelho");
    }
}

class Azul implements Cor{
    @Override
    public void aplicarCor() {
        System.out.println("Aplicando a cor: azul");
    }
}