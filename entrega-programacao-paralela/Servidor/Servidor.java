import java.io.IOException;
import java.util.Scanner;

public class Servidor {
    public static void main(String[] args) {
        if (args.length > 1) {
            System.err.println("Uso: java Servidor [PORTA]");
            return;
        }

        try {
            int porta = args.length == 0 ? 3000 : Integer.parseInt(args[0]);
            if (porta < 1 || porta > 65535) {
                throw new IllegalArgumentException("A porta deve estar entre 1 e 65535.");
            }
            executar(porta);
        } catch (IOException | IllegalArgumentException erro) {
            System.err.println("Erro no servidor: " + erro.getMessage());
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
        }
    }

    private static void executar(int porta) throws IOException, InterruptedException {
        AceitadoraDeConexao aceitadora = new AceitadoraDeConexao(porta);
        try (Scanner teclado = new Scanner(System.in)) {
            aceitadora.start();
            System.out.println("Servidor ativo na porta " + porta + ".");
            System.out.println("Processadores disponíveis: " + Runtime.getRuntime().availableProcessors());
            System.out.println("Digite DESATIVAR para encerrar.");

            while (teclado.hasNextLine()) {
                if (teclado.nextLine().trim().equalsIgnoreCase("DESATIVAR")) {
                    break;
                }
                System.err.println("Comando inválido. Digite DESATIVAR.");
            }
        } finally {
            aceitadora.close();
        }
        aceitadora.join();
        System.out.println("Servidor desativado.");
    }
}
