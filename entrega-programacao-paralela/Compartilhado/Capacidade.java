public final class Capacidade extends Comunicado {
    private static final long serialVersionUID = 1L;
    private final int processadores;

    public Capacidade(int processadores) {
        this.processadores = processadores;
    }

    public int getProcessadores() {
        return processadores;
    }
}
