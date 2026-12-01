import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;

public class SupervisoraDeConexao extends Thread {
    private final Socket conexao;

    public SupervisoraDeConexao(Socket conexao) {
        this.conexao = conexao;
    }

    @Override
    public void run() {
        try (Parceiro cliente = new Parceiro(conexao)) {
            atender(cliente);
        } catch (EOFException desconexao) {
            System.out.println("Cliente desconectado.");
        } catch (IOException | ClassNotFoundException | RuntimeException erro) {
            if (!conexao.isClosed()) {
                System.err.println("Erro na conexão: " + erro.getMessage());
            }
        }
    }

    private void atender(Parceiro cliente) throws IOException, ClassNotFoundException {
        byte[] resultado = null;
        for (;;) {
            Comunicado pedido = cliente.receber();
            if (pedido instanceof PedidoParaSair) {
                return;
            }
            if (pedido instanceof PedidoDeCapacidade) {
                cliente.enviar(new Capacidade(Runtime.getRuntime().availableProcessors()));
            } else if (pedido instanceof PedidoDeOrdenacao) {
                resultado = OrdenadorParalelo.ordenar(((PedidoDeOrdenacao) pedido).getParte());
                cliente.enviar(new OrdenacaoPronta());
            } else if (pedido instanceof PedidoDeMergeamento) {
                PedidoDeMergeamento merge = (PedidoDeMergeamento) pedido;
                resultado = MergeSort.merge(merge.getA(), merge.getB());
                cliente.enviar(new MergeamentoPronto());
            } else if (pedido instanceof PedidoDeResultado && resultado != null) {
                cliente.enviar(new Resultado(resultado));
            } else {
                throw new IOException("Pedido inválido para o estado da conexão.");
            }
        }
    }
}
