// Divide o vetor do CLIENTE em partes de tamanho proporcional ao
// peso (poder computacional) de cada servidor. Como o Coordenador do
// professor, o ultimo servidor leva o resto da divisao inteira.
public class Divisor
{
    // Tamanhos de cada parte: n*peso[i]/soma, e o ultimo leva o resto.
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
        int   usado=0;

        for (int i=0; i<pesos.length-1; i++)
        {
            ret[i] = (int)(((long)n*pesos[i])/soma); // long evita estouro de int
            usado += ret[i];
        }
        ret[pesos.length-1] = n-usado;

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
