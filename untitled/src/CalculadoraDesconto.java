public class CalculadoraDesconto {
    private Desconto desconto;
    private Double valor;


    public CalculadoraDesconto(Desconto desconto, Double valor) {
        this.desconto = desconto;
        this.valor = valor;
    }

    public Double CalcularValorFinal() {
        return desconto.calcular(valor);
    }
}
