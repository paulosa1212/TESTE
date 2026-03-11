public class DescontoNenhum implements Desconto{
    @Override
    public double calcular(double valor) {
        return valor*0;
    }

    @Override
    public void descricao() {
        Desconto.super.descricao();
    }
}
