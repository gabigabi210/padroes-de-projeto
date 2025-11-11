package bridge.controle;

public class Main {
    public static void main(String[] args) {
        Dispositivo tvLG = new TV();
        Dispositivo radioSony = new Radio();
        Dispositivo videoGame = new VideoGame();

        ControleSimples controleTV = new ControleSimples(tvLG);
        System.out.println("Usando controle simples na tv: ");
        controleTV.power();
        controleTV.aumentaVolume(56);

        ControleSimples controleRadio = new ControleSimples(radioSony);
        System.out.println("Usando controle simples no radio: ");
        controleRadio.power();
        controleRadio.aumentaVolume(80);

        ControleSimples controleVideoGame = new ControleSimples(videoGame);
        System.out.println("Usando controle simples no videogame");
        controleVideoGame.power();
        controleVideoGame.aumentaVolume(12);

        ControleComplexo controleComplexoTV = new ControleComplexo(tvLG);
        System.out.println("Usando controle complexo na TV: ");
        controleComplexoTV.power();
        controleComplexoTV.aumentaVolume(53);
    }
}
