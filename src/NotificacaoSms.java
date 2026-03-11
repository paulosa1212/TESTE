public class NotificacaoSms implements Notificacao {
    @Override
    public void enviar(String msg) {
        System.out.println("notificaçao SMS: ZONA AMARELA= PERIGO MEDIO"+msg);
    }

}
