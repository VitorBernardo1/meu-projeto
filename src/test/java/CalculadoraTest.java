// Caminho: src/test/java/CalculadoraTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraTest {

    @Test
    public void testSoma() {
        Calculadora calc = new Calculadora();
        // Verifica se a soma de 2 + 3 é realmente igual a 5
        assertEquals(5, calc.soma(2, 3)); 
    }
}