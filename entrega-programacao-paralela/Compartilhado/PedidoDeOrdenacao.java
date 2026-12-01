public final class PedidoDeOrdenacao extends Comunicado {
    private static final long serialVersionUID = 1L;
    private final byte[] parte;

    public PedidoDeOrdenacao(byte[] parte) {
        this.parte = parte;
    }

    public byte[] getParte() {
        return parte;
    }
}
