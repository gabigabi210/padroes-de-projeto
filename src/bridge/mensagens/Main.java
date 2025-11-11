package bridge.mensagens;

public class Main {
    public static void main(String[] args) {
        CanalEnvio emailSender = new EmailSender();
        CanalEnvio smsSender = new SMSSender();

        MensagemAlerta mensagemAlerta = new MensagemAlerta(emailSender);
        System.out.println("Mandando uma mensagem de alerta por email");
        mensagemAlerta.enviarMensagem("gabi");

        MensagemPromocional mensagemPromocional = new MensagemPromocional(smsSender);
        System.out.println("Mandando um mensagem promocional por sms");
        mensagemPromocional.enviarMensagem("123456789");
    }


}
