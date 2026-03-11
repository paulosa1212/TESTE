public class DescontoCupom implements Desconto {
    @Override
    public double calcular(double valor) {
        return valor * 0.15;
    }
}
