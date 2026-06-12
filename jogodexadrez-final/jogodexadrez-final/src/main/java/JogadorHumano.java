class JogadorHumano extends Jogador
{
    public JogadorHumano(char cor)
    {
        super(cor);
    }

    @Override
    public boolean jogar(Tabuleiro tabuleiro, String NomeDaPeca, int numeroDaCasa)
    {
        System.out.println("Jogador humano (" + cor + ") jogando com a peca " + NomeDaPeca + " na casa " + numeroDaCasa);
        return true;
    }
}
