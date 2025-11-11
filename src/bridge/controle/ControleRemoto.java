package bridge.controle;
// Abstraction
abstract class ControleRemoto {
    protected Dispositivo dispositivo; // ponte

    public ControleRemoto(Dispositivo dispositivo){
        this.dispositivo = dispositivo;
    }
    public void power(){
        if (dispositivo.estaLigado()){
            dispositivo.desligar();
        } else {
            dispositivo.ligar();
        }
    }
}
// Refined Abstraction
class ControleSimples extends ControleRemoto {

    public ControleSimples(Dispositivo dispositivo) {
        super(dispositivo);
    }
    public void aumentaVolume(int nivel) {
        System.out.println("Aumentando o volume...");
        dispositivo.setVolume(nivel);
    }
}

class ControleComplexo extends ControleRemoto{

    public ControleComplexo(Dispositivo dispositivo) {
        super(dispositivo);
    }

    public void aumentaVolume(int nivel) {
        System.out.println("Aumentando o volume de forma complexa...");
        dispositivo.setVolume(nivel);
    }
}