public enum TipoDescontp {
    CUPOM {
        @Override
        public Desconto criarDesconto() {
            return new DescontoCupom();
        }
    },

    FIDELIDADE {
        @Override
        public Desconto criarDesconto() {
            return new DescontoFidelidade();
        }
    },
    NENHUM {
        @Override
        public Desconto criarDesconto() {
            return new DescontoNenhum();
        }
    };

    public abstract Desconto criarDesconto();
}
