class Rei extends Peca
{
    public Rei(char cor) { super("K0" + cor); }
}

class Rainha extends Peca
{
    public Rainha(char cor) { super("Q0" + cor); }
}

class Torre extends Peca
{
    public Torre(int numero, char cor) { super("T" + numero + cor); }
}

class Bispo extends Peca
{
    public Bispo(int numero, char cor) { super("B" + numero + cor); }
}

class Cavalo extends Peca
{
    public Cavalo(int numero, char cor) { super("H" + numero + cor); }
}

class Peao extends Peca
{
    public Peao(int numero, char cor) { super("P" + numero + cor); }
}
