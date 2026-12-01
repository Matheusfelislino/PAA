import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public final class Parceiro implements AutoCloseable {
    private final Socket conexao;
    private final ObjectInputStream receptor;
    private final ObjectOutputStream transmissor;

    public Parceiro(Socket conexao) throws IOException {
        this.conexao = conexao;
        transmissor = new ObjectOutputStream(conexao.getOutputStream());
        transmissor.flush();
        receptor = new ObjectInputStream(conexao.getInputStream());
        receptor.setObjectInputFilter(Comunicado::filtrar);
    }

    public void enviar(Comunicado mensagem) throws IOException {
        transmissor.writeObject(mensagem);
        transmissor.reset();
        transmissor.flush();
    }

    public Comunicado receber() throws IOException, ClassNotFoundException {
        Object mensagem = receptor.readObject();
        if (!(mensagem instanceof Comunicado)) {
            throw new IOException("Mensagem inválida.");
        }
        return (Comunicado) mensagem;
    }

    @Override
    public void close() throws IOException {
        conexao.close();
    }
}
