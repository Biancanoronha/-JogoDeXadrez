class Tabuleiro
{
    private String[][] casas = new String[8][8];
    private boolean jogoAcabou = false;

    public Tabuleiro()
    {
        // Inicializa todas as casas com três espaços em branco
        for (int i = 0; i < 8; i++)
        {
            for (int j = 0; j < 8; j++)
            {
                casas[i][j] = "   ";
            }
        }

        colocarPecas();
        mostrar();
    }

    private void colocarPecas()
    {
        // Pecas brancas - linha 0 (row index 7) e peoes linha 1 (row index 6)
        casas[7][0] = new Torre(1, 'b').getNome();
        casas[7][1] = new Cavalo(1, 'b').getNome();
        casas[7][2] = new Bispo(1, 'b').getNome();
        casas[7][3] = new Rainha('b').getNome();
        casas[7][4] = new Rei('b').getNome();
        casas[7][5] = new Bispo(2, 'b').getNome();
        casas[7][6] = new Cavalo(2, 'b').getNome();
        casas[7][7] = new Torre(2, 'b').getNome();

        for (int i = 0; i < 8; i++)
        {
            casas[6][i] = new Peao(i + 1, 'b').getNome();
        }

        // Pecas pretas - linha 8 (row index 0) e peoes linha 7 (row index 1)
        casas[0][0] = new Torre(1, 'p').getNome();
        casas[0][1] = new Cavalo(1, 'p').getNome();
        casas[0][2] = new Bispo(1, 'p').getNome();
        casas[0][3] = new Rainha('p').getNome();
        casas[0][4] = new Rei('p').getNome();
        casas[0][5] = new Bispo(2, 'p').getNome();
        casas[0][6] = new Cavalo(2, 'p').getNome();
        casas[0][7] = new Torre(2, 'p').getNome();

        for (int i = 0; i < 8; i++)
        {
            casas[1][i] = new Peao(i + 1, 'p').getNome();
        }
    }

    public void mostrar()
    {
        System.out.println("  +-----+-----+-----+-----+-----+-----+-----+-----+");
        for (int i = 0; i < 8; i++)
        {
            System.out.print((8 - i) + " |");
            for (int j = 0; j < 8; j++)
            {
                System.out.print(" " + casas[i][j] + " |");
            }
            System.out.println();
            System.out.println("  +-----+-----+-----+-----+-----+-----+-----+-----+");
        }
        System.out.println("     a     b     c     d     e     f     g     h");
    }

    public boolean acabouOJogo()
    {
        return jogoAcabou;
    }

    public void setJogoAcabou(boolean jogoAcabou)
    {
        this.jogoAcabou = jogoAcabou;
    }

    public String[][] getCasas()
    {
        return casas;
    }
}
