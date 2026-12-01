import java.util.Arrays;

// Divide o vetor em fatias proporcionais ao peso de cada servidor.
public class Divisor
{
    // Distribui as sobras pelas maiores partes fracionárias das cotas.
    // Se houver mais servidores do que elementos, alguns recebem 0.
    public static int[] tamanhos (int n, int[] pesos)
    {
        if (n<0)
            throw new IllegalArgumentException ("Tamanho invalido!");

        if (pesos==null || pesos.length==0)
            throw new IllegalArgumentException ("Pesos ausentes!");

        long soma=0;
        for (int peso:pesos)
        {
            if (peso<=0)
                throw new IllegalArgumentException ("Todo peso deve ser maior que zero!");
            soma += peso;
        }

        int[] ret = new int[pesos.length];
        long[] restos = new long[pesos.length];
        Integer[] ordem = new Integer[pesos.length];
        int usado = 0;
        for (int i = 0; i < pesos.length; i++)
        {
            long cota = (long) n * pesos[i];
            ret[i] = (int) (cota / soma);
            restos[i] = cota % soma;
            ordem[i] = i;
            usado += ret[i];
        }
        Arrays.sort(ordem, (a, b) -> Long.compare(restos[b], restos[a]));
        for (int i = 0; i < n - usado; i++)
            ret[ordem[i]]++;

        return ret;
    }

    // Copia cada fatia do vetor para um novo vetor, na ordem dos servidores.
    public static byte[][] dividir (byte[] vetor, int[] pesos)
    {
        if (vetor==null)
            throw new IllegalArgumentException ("Vetor ausente!");

        int[]    tamanhos = Divisor.tamanhos (vetor.length, pesos);
        byte[][] partes   = new byte[tamanhos.length][];
        int      inicio   = 0;

        for (int i=0; i<tamanhos.length; i++)
        {
            partes[i] = new byte[tamanhos[i]];
            System.arraycopy (vetor, inicio, partes[i], 0, tamanhos[i]);
            inicio += tamanhos[i];
        }

        return partes;
    }
}
