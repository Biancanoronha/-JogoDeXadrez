import org.junit.Test;
import static org.junit.Assert.*;

public class TabuleiroTest
{
    @Test
    public void testTabuleiroCriado()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        assertNotNull(tabuleiro);
    }

    @Test
    public void testTamanhoDoTabuleiro()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        assertEquals(8, tabuleiro.getCasas().length);
        assertEquals(8, tabuleiro.getCasas()[0].length);
    }

    @Test
    public void testJogoNaoAcabouNoInicio()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        assertFalse(tabuleiro.acabouOJogo());
    }

    @Test
    public void testFinalizarJogo()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.setJogoAcabou(true);
        assertTrue(tabuleiro.acabouOJogo());
    }

    @Test
    public void testPecasColocadas()
    {
        Tabuleiro tabuleiro = new Tabuleiro();
        // Rei branco deve estar na posicao [7][4]
        assertEquals("K0b", tabuleiro.getCasas()[7][4]);
        // Rei preto deve estar na posicao [0][4]
        assertEquals("K0p", tabuleiro.getCasas()[0][4]);
    }
}
