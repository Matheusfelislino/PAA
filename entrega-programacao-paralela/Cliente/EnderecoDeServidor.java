// Representa um argumento do CLIENTE no formato host:porta
// ou host:porta:peso. O peso (poder computacional relativo da
// maquina do servidor) é opcional. Se omitido, o cliente consulta o servidor.
public class EnderecoDeServidor
{
    private String host;
    private int    porta;
    private int    peso;

    public EnderecoDeServidor (String argumento) throws Exception
    {
        if (argumento==null)
            throw new Exception ("Argumento ausente");

        String[] partes = argumento.split (":", -1);
        if (partes.length<2 || partes.length>3)
            throw new Exception ("Use host:porta ou host:porta:peso");

        try
        {
            this.host  = partes[0];
            this.porta = Integer.parseInt (partes[1]);
            this.peso  = (partes.length==3) ? Integer.parseInt (partes[2]) : 0;
        }
        catch (NumberFormatException erro)
        {
            throw new Exception ("Porta e peso devem ser inteiros");
        }

        if (this.host.length()==0)
            throw new Exception ("Host ausente");

        if (this.porta<1 || this.porta>65535)
            throw new Exception ("Porta invalida");

        if (partes.length==3 && this.peso<1)
            throw new Exception ("O peso deve ser maior que zero");
    }

    public String getHost  () { return this.host;  }
    public int    getPorta () { return this.porta; }
    public int    getPeso  () { return this.peso;  }

    public String toString ()
    {
        return this.host+":"+this.porta;
    }
}
