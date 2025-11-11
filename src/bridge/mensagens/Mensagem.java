package bridge.mensagens;

abstract class Mensagem {
    protected CanalEnvio canalEnvio; //bridge
    public Mensagem(CanalEnvio canalEnvio){
        this.canalEnvio = canalEnvio;
    }
    public abstract void enviarMensagem(String destinatario);
}
//refined abstraction
class MensagemAlerta extends Mensagem{

    public MensagemAlerta(CanalEnvio canalEnvio) {
        super(canalEnvio);
    }

    @Override
    public void enviarMensagem(String destinatario) {
        String conteudo = "ALERTA: " + destinatario + ", o sistema detectou um erro crítico!";
        canalEnvio.enviar(conteudo, destinatario);
    }

}


class MensagemPromocional extends Mensagem{
    MensagemPromocional(CanalEnvio canalEnvio){
        super(canalEnvio);
    }

    @Override
    public void enviarMensagem(String destinatario) {
        String conteudo = "PROMOÇÃO: " + destinatario + ", novo desconto liberado para você!";
        canalEnvio.enviar(conteudo, destinatario);
    }
}