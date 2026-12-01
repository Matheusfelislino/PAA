import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class AceitadoraDeConexao extends Thread implements AutoCloseable {
    private final ServerSocket escuta;
    private Socket conexaoAtiva;

    public AceitadoraDeConexao(int porta) throws IOException {
        escuta = new ServerSocket(porta);
    }

    @Override
    public void run() {
        try {
            while (!escuta.isClosed()) {
                try (Socket conexao = escuta.accept()) {
                    synchronized (this) {
                        if (escuta.isClosed()) {
                            return;
                        }
                        conexaoAtiva = conexao;
                    }

                    SupervisoraDeConexao supervisora = new SupervisoraDeConexao(conexao);
                    supervisora.start();
                    supervisora.join();
                } finally {
                    synchronized (this) {
                        conexaoAtiva = null;
                    }
                }
            }
        } catch (IOException erro) {
            if (!escuta.isClosed()) {
                System.err.println("Erro ao aceitar conexões: " + erro.getMessage());
            }
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public synchronized void close() throws IOException {
        try {
            escuta.close();
        } finally {
            if (conexaoAtiva != null) {
                conexaoAtiva.close();
            }
        }
    }
}
