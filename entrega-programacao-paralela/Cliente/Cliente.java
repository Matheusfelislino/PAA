import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Uso: java Cliente host:porta[:peso] [host:porta[:peso] ...]");
            return;
        }

        try {
            EnderecoDeServidor[] enderecos = new EnderecoDeServidor[args.length];
            for (int i = 0; i < args.length; i++) {
                enderecos[i] = new EnderecoDeServidor(args[i]);
            }

            byte[] vetor = Util.criarVetor();
            byte[] resultado = ordenar(vetor, enderecos);
            System.out.println("Ordenação distribuída concluída com " + resultado.length + " elementos.");
            Util.perguntarImpressao(resultado);
        } catch (Exception erro) {
            System.err.println("Erro no cliente: " + erro.getMessage());
        }
    }

    private static byte[] ordenar(byte[] vetor, EnderecoDeServidor[] enderecos) throws Exception {
        List<Parceiro> servidores = new ArrayList<>();
        try {
            for (EnderecoDeServidor endereco : enderecos) {
                servidores.add(conectar(endereco));
            }

            int[] pesos = obterPesos(enderecos, servidores);
            byte[][] fatias = Divisor.dividir(vetor, pesos);
            List<byte[]> resultados = new ArrayList<>();

            for (int i = 0; i < servidores.size(); i++) {
                System.out.println(enderecos[i] + ", peso " + pesos[i] + ": " + fatias[i].length + " elementos.");
                servidores.get(i).enviar(new PedidoDeOrdenacao(fatias[i]));
            }
            for (Parceiro servidor : servidores) {
                resultados.add(obterResultado(servidor, OrdenacaoPronta.class));
            }

            return juntar(resultados, servidores);
        } finally {
            for (Parceiro servidor : servidores) {
                try (Parceiro conexao = servidor) {
                    conexao.enviar(new PedidoParaSair());
                } catch (IOException erro) {
                    System.err.println("Erro ao encerrar conexão: " + erro.getMessage());
                }
            }
        }
    }

    private static Parceiro conectar(EnderecoDeServidor endereco) throws IOException {
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress(endereco.getHost(), endereco.getPorta()), 5000);
            socket.setSoTimeout(5000);
            Parceiro parceiro = new Parceiro(socket);
            socket.setSoTimeout(0);
            return parceiro;
        } catch (IOException | RuntimeException erro) {
            try {
                socket.close();
            } catch (IOException fechamento) {
                erro.addSuppressed(fechamento);
            }
            throw new IOException("Falha ao conectar a " + endereco + ": " + erro.getMessage(), erro);
        }
    }

    private static int[] obterPesos(EnderecoDeServidor[] enderecos, List<Parceiro> servidores)
            throws IOException, ClassNotFoundException {
        int[] pesos = new int[enderecos.length];
        for (int i = 0; i < enderecos.length; i++) {
            pesos[i] = enderecos[i].getPeso();
            if (pesos[i] == 0) {
                Parceiro servidor = servidores.get(i);
                servidor.enviar(new PedidoDeCapacidade());
                pesos[i] = receber(servidor, Capacidade.class).getProcessadores();
            }
        }
        return pesos;
    }

    private static byte[] juntar(List<byte[]> partes, List<Parceiro> servidores)
            throws IOException, ClassNotFoundException {
        while (partes.size() > 1) {
            int pares = partes.size() / 2;
            for (int i = 0; i < pares; i++) {
                servidores.get(i).enviar(new PedidoDeMergeamento(partes.get(2 * i), partes.get(2 * i + 1)));
            }

            List<byte[]> proximaRodada = new ArrayList<>();
            for (int i = 0; i < pares; i++) {
                proximaRodada.add(obterResultado(servidores.get(i), MergeamentoPronto.class));
            }
            if (partes.size() % 2 != 0) {
                proximaRodada.add(partes.get(partes.size() - 1));
            }
            partes = proximaRodada;
        }
        return partes.get(0);
    }

    private static byte[] obterResultado(Parceiro servidor, Class<? extends Comunicado> confirmacao)
            throws IOException, ClassNotFoundException {
        receber(servidor, confirmacao);
        servidor.enviar(new PedidoDeResultado());
        return receber(servidor, Resultado.class).getVetor();
    }

    private static <T extends Comunicado> T receber(Parceiro servidor, Class<T> tipo)
            throws IOException, ClassNotFoundException {
        Comunicado recebido = servidor.receber();
        if (!tipo.isInstance(recebido)) {
            throw new IOException("Resposta inesperada. Esperada: " + tipo.getSimpleName());
        }
        return tipo.cast(recebido);
    }
}
