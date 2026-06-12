import org.junit.Test;
import static org.junit.Assert.*;

public class JogadorTest
{
    @Test
    public void testJogadorHumanoCorValida()
    {
        JogadorHumano jogador = new JogadorHumano('b');
        assertEquals('b', jogador.getCor());
    }

    @Test
    public void testJogadorSinteticoCorValida()
    {
        JogadorSintetico jogador = new JogadorSintetico('p');
        assertEquals('p', jogador.getCor());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testJogadorCorInvalida()
    {
        new JogadorHumano('x');
    }

    @Test
    public void testJogadorHumanoJogar()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        JogadorHumano jogador = new JogadorHumano('b');
        assertTrue(jogador.jogar(tabuleiro, "P1b", 1));
    }

    @Test
    public void testJogadorSinteticoJogar()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        JogadorSintetico jogador = new JogadorSintetico('p');
        assertTrue(jogador.jogar(tabuleiro, "P1p", 1));
    }
}
