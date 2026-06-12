import org.junit.Test;
import static org.junit.Assert.*;

public class PecaTest
{
    @Test
    public void testReiBranco()
    {
        Rei rei = new Rei('b');
        assertEquals("K0b", rei.getNome());
    }

    @Test
    public void testReiPreto()
    {
        Rei rei = new Rei('p');
        assertEquals("K0p", rei.getNome());
    }

    @Test
    public void testRainhaBranca()
    {
        Rainha rainha = new Rainha('b');
        assertEquals("Q0b", rainha.getNome());
    }

    @Test
    public void testTorre()
    {
        Torre torre1 = new Torre(1, 'b');
        Torre torre2 = new Torre(2, 'b');
        assertEquals("T1b", torre1.getNome());
        assertEquals("T2b", torre2.getNome());
    }

    @Test
    public void testBispo()
    {
        Bispo bispo = new Bispo(1, 'p');
        assertEquals("B1p", bispo.getNome());
    }

    @Test
    public void testCavalo()
    {
        Cavalo cavalo = new Cavalo(2, 'b');
        assertEquals("H2b", cavalo.getNome());
    }

    @Test
    public void testPeao()
    {
        Peao peao = new Peao(5, 'p');
        assertEquals("P5p", peao.getNome());
    }
}
