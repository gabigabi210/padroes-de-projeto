package bridge;

public class Main {
    public static void main(String[] args) {
        Cor vermelho = new Vermelho();
        Cor azul = new Azul();
        Forma circuloVermelho = new Circulo(vermelho);
        circuloVermelho.desenhar();
        Forma quadradoAzul = new Quadrado(azul);
        quadradoAzul.desenhar();
        Forma circuloAzul = new Circulo(azul);
        circuloAzul.desenhar();
        Forma quadradoVermelho = new Quadrado(vermelho);
        quadradoVermelho.desenhar();
    }
}
