public class SistemaDeAlerta {
    private Notificacao notificacao;

    public SistemaDeAlerta(Notificacao notificacao) {
        this.notificacao = notificacao;
    }
    public void dispararAlerta(String msg){
        notificacao.enviar( msg);

    }

    public Notificacao getNotificacao() {
        return notificacao;
    }

    public void setNotificacao(Notificacao notificacao) {
        this.notificacao = notificacao;
    }
}
