public class NotificacaoWhatsapp implements Notificacao{
    @Override
    public void enviar(String msg) {
        System.out.println("notificaçao SMS: ZONA VERMEHA= PERIGO ALTO"+msg);
    }
}
