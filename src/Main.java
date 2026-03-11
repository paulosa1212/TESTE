import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("digite a mensagem de alerta");
        String msg=sc.nextLine();
        System.out.println("qual notificacao deseja enviar? ");
        System.out.println("digite 1 para sms,2 para email, 3 para zap");
        int numero= sc.nextInt();

        switch (numero){
            case 1:SistemaDeAlerta n1=new SistemaDeAlerta(new NotificacaoSms());
                n1.dispararAlerta(msg);
                break;
            case 2:SistemaDeAlerta n2=new SistemaDeAlerta(new NotificacaoEmail());
                n2.dispararAlerta(msg);
                break;
            case 3:SistemaDeAlerta n3=new SistemaDeAlerta(new NotificacaoWhatsapp());
                n3.dispararAlerta(msg);
                break;
            default:throw new IllegalArgumentException ("NUMERO INVALIDO");

        }

    }

}
