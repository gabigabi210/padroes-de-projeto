package bridge.mensagens;
//implementor
public interface CanalEnvio {
    void enviar(String conteudo, String destinatario);
}
// concrete implementor
class EmailSender implements CanalEnvio{
    @Override
    public void enviar(String conteudo, String destinatario) {
        System.out.println("Enviando o email: " + conteudo + "para: " + destinatario);
    }
}

class SMSSender implements CanalEnvio{
    @Override
    public void enviar(String conteudo, String destinatario) {
        System.out.println("Enviando o sms: " + conteudo + "para: " + destinatario);
    }
}