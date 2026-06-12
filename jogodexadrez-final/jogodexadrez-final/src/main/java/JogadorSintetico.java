class JogadorSintetico extends Jogador
{
    public JogadorSintetico(char cor)
    {
        super(cor);
    }

    @Override
    public boolean jogar(Tabuleiro tabuleiro, String NomeDaPeca, int numeroDaCasa)
    {
        System.out.println("Jogador sintetico (" + cor + ") jogando com a peca " + NomeDaPeca + " na casa " + numeroDaCasa);
        return true;
    }
}
