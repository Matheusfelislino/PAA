import java.io.ObjectInputFilter;
import java.io.Serializable;
import java.util.Set;

public abstract class Comunicado implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Set<Class<?>> TIPOS = Set.of(
        Comunicado.class, byte[].class, PedidoDeOrdenacao.class,
        OrdenacaoPronta.class, PedidoDeMergeamento.class, MergeamentoPronto.class,
        PedidoDeResultado.class, Resultado.class, PedidoParaSair.class,
        PedidoDeCapacidade.class, Capacidade.class
    );

    static ObjectInputFilter.Status filtrar(ObjectInputFilter.FilterInfo info) {
        if (info.depth() > 4) {
            return ObjectInputFilter.Status.REJECTED;
        }
        Class<?> tipo = info.serialClass();
        if (tipo == null) {
            return ObjectInputFilter.Status.UNDECIDED;
        }
        return TIPOS.contains(tipo) ? ObjectInputFilter.Status.ALLOWED
                                    : ObjectInputFilter.Status.REJECTED;
    }
}
