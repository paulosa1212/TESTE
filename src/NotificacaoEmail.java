public class NotificacaoEmail implements Notificacao{
    @Override
    public void enviar(String msg) {
        System.out.println("notificaçao SMS: ZONA BRANCA= PERIGO LEVE"+msg);
    }
}
