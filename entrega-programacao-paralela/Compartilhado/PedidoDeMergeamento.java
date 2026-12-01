public final class PedidoDeMergeamento extends Comunicado {
    private static final long serialVersionUID = 1L;
    private final byte[] a;
    private final byte[] b;

    public PedidoDeMergeamento(byte[] a, byte[] b) {
        this.a = a;
        this.b = b;
    }

    public byte[] getA() {
        return a;
    }

    public byte[] getB() {
        return b;
    }
}
