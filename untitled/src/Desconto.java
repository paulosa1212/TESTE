public interface Desconto {
    double calcular(double valor);
    default void descricao(){
        System.out.println("tipo de desconto");
    }
}
