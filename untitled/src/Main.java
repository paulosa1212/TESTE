import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean validar = false;
        while (!validar) {
            try {


            System.out.println("qual valor base para desconto");
            Double valor = sc.nextDouble();
            if (valor<=0){
                throw new IllegalArgumentException("erro");
            }
            sc.nextLine();

            System.out.println("qual tipo de desconto CUPOM/FIDELIDADE/NENHUM");
            TipoDescontp tipo = TipoDescontp.valueOf(sc.nextLine().toUpperCase());
            Desconto desconto = tipo.criarDesconto();
            CalculadoraDesconto calc = new CalculadoraDesconto(desconto, valor);
            System.out.println(calc.CalcularValorFinal());
            desconto.descricao();
            validar=true;
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
                sc.nextLine();
            }catch (InputMismatchException e){
                System.out.println(e.getMessage());
                sc.nextLine();
            }
        }

        sc.close();
    }
}
