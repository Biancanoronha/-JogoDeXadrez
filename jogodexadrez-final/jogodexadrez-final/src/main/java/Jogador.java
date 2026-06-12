abstract class Jogador implements JogadorInterface
{
    protected char cor;

    public Jogador(char cor)
    {
        if (cor != 'p' && cor != 'b')
        {
            throw new IllegalArgumentException("Cor invalida. Use 'p' para preto ou 'b' para branco.");
        }
        this.cor = cor;
    }

    public char getCor()
    {
        return cor;
    }
}
