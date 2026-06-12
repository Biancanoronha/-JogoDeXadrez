class JogoDeXadrez implements Jogo
{
    public static void main(String[] args)
    {
        JogoDeXadrez jogo = new JogoDeXadrez();
        jogo.iniciar();
        System.out.println("Bianca Teixeira");
    }

    @Override
    public void iniciar()
    {
        Tabuleiro tabuleiro = new Tabuleiro();

        Jogador jogador1 = new JogadorHumano('b');
        Jogador jogador2 = new JogadorSintetico('p');

        while (!tabuleiro.acabouOJogo())
        {
            jogador1.jogar(tabuleiro, "P1b", 1);
            jogador2.jogar(tabuleiro, "P1p", 1);

            // Para o loop apos uma rodada (simulacao basica)
            tabuleiro.setJogoAcabou(true);
        }
    }
}
