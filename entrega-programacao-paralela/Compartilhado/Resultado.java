public final class Resultado extends Comunicado {
    private static final long serialVersionUID = 1L;
    private final byte[] vetor;

    public Resultado(byte[] vetor) {
        this.vetor = vetor;
    }

    public byte[] getVetor() {
        return vetor;
    }
}
