package bridge.controle;
// implementor
public interface Dispositivo {
    boolean estaLigado();
    void ligar();
    void desligar();
    void setVolume(int porcento);
}
// concrete implementor
class TV implements Dispositivo {
    private boolean ligado = false;
    @Override
    public boolean estaLigado() {
        return ligado;
    }

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("TV ligada");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("TV desligada");
    }

    @Override
    public void setVolume(int porcento) {
        System.out.println("TV: volume ajustado para " + porcento);
    }
}


class Radio implements Dispositivo{
    private boolean ligado = false;
    @Override
    public boolean estaLigado() {
        return ligado;
    }

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Radio ligado");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Radio desligado");
    }

    @Override
    public void setVolume(int porcento) {
        System.out.println("Radio: volume ajustado para " + porcento);
    }
}

class VideoGame implements Dispositivo {
    private boolean ligado = false;
    @Override
    public boolean estaLigado() {
        return ligado;
    }

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("O videogame está ligado");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("O videogame está desligado");
    }

    @Override
    public void setVolume(int porcento) {
        System.out.println("Videogame : o volume foi ajustado para " + porcento);
    }
}