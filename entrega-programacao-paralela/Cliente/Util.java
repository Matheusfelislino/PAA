import java.util.Random;

// Utilitarios do CLIENTE: perguntas ao usuario, criacao do vetor
// (digitado ou aleatorio) e impressao. Veio da Util da Atividade 1,
// agora usando a classe Teclado do professor (um unico leitor de entrada).
public class Util
{
    public static int perguntarTamanho ()
    {
        for(;;)
        {
            System.out.print ("Quantos elementos tera o vetor? ");
            String linha = lerLinha ();
            try
            {
                int tamanho = Integer.parseInt (linha);
                if (tamanho<=0)
                    throw new Exception ("O tamanho deve ser maior que zero!");
                return tamanho;
            }
            catch (Exception erro)
            {
                System.err.println (erro.getMessage()+"\n");
            }
        }
    }

    // true  = o usuario prefere digitar valor por valor
    // false = o usuario prefere popular aleatoriamente
    public static boolean perguntarSeDigita ()
    {
        for(;;)
        {
            System.out.print ("Preencher (1) a mao ou (2) automaticamente? ");
            String opcao = lerLinha ();
            if (opcao.equals("1")) return true;
            if (opcao.equals("2")) return false;

            System.err.println ("Opcao invalida!\n");
        }
    }

    public static byte[] gerarAleatorio (int n)
    {
        if (n<0)
            throw new IllegalArgumentException ("Tamanho invalido!");

        byte[] ret = new byte[n];
        Random gerador = new Random ();

        for (int i=0; i<n; i++)
            ret[i] = (byte)gerador.nextInt (101);

        return ret;
    }

    public static byte[] lerManual (int n)
    {
        if (n<0)
            throw new IllegalArgumentException ("Tamanho invalido!");

        byte[] ret = new byte[n];

        for (int i=0; i<n; i++)
        {
            boolean leu=false;

            while (!leu)
            {
                System.out.print ("v["+i+"] = ");
                String linha = lerLinha ();
                try
                {
                    ret[i] = Byte.parseByte (linha);
                    leu = true;
                }
                catch (Exception erro)
                {
                    System.err.println ("Byte invalido!");
                }
            }
        }

        return ret;
    }

    private static String lerLinha ()
    {
        String linha = Teclado.getUmString ();
        if (linha == null)
            throw new IllegalStateException ("Entrada encerrada.");
        return linha.trim ();
    }

    // Faz tudo o que o item 2 do enunciado pede antes de conectar:
    // pergunta o tamanho, pergunta como preencher e devolve o vetor.
    public static byte[] criarVetor ()
    {
        int     tamanho = Util.perguntarTamanho ();
        boolean digita  = Util.perguntarSeDigita ();

        byte[] vetor = digita ? Util.lerManual (tamanho)
                              : Util.gerarAleatorio (tamanho);

        System.out.println ("[LOG] Vetor criado com "+tamanho+" elementos.");
        return vetor;
    }

    // ini inclusivo, fim EXCLUSIVO (igual ao que o menu pergunta).
    public static void imprimir (byte[] v, int ini, int fim)
    {
        if (v==null)
            throw new IllegalArgumentException ("Vetor ausente!");

        if (ini<0)          ini = 0;
        if (fim>v.length)   fim = v.length;

        if (ini>=fim)
        {
            System.out.println ("[]");
            return;
        }

        StringBuilder sb = new StringBuilder ("[");
        for (int i=ini; i<fim; i++)
        {
            if (i>ini) sb.append (", ");
            sb.append (v[i]);
        }
        sb.append ("]");

        System.out.println (sb);
    }

    public static void perguntarImpressao (byte[] vetor)
    {
        for(;;)
        {
            System.out.print ("Imprimir (1) o vetor todo, (2) um trecho ou (0) nada? ");
            String opcao = Teclado.getUmString ();
            if (opcao==null) return;
            opcao = opcao.trim();

            if (opcao.equals("0"))
                return;

            if (opcao.equals("1"))
            {
                Util.imprimir (vetor, 0, vetor.length);
                return;
            }

            if (opcao.equals("2"))
            {
                try
                {
                    System.out.print ("Posicao inicial: ");
                    int de  = Teclado.getUmInt ();
                    System.out.print ("Posicao final (exclusiva): ");
                    int ate = Teclado.getUmInt ();
                    Util.imprimir (vetor, de, ate);
                    return;
                }
                catch (Exception erro)
                {
                    System.err.println ("Valor invalido!\n");
                    continue;
                }
            }

            System.err.println ("Opcao invalida!\n");
        }
    }

    public static boolean estaOrdenado (byte[] v)
    {
        if (v==null)
            return false;

        for (int i=1; i<v.length; i++)
            if (v[i-1]>v[i])
                return false;

        return true;
    }
}
