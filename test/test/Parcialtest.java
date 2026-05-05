package test.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import logica.Parcial;

public class Parcialtest {
    private Parcial parcial = new Parcial();

    @Test
    public void testPotenciado() throws Exception {
        assertEquals(1, parcial.potenciado(5, 0));
        assertEquals(1, parcial.potenciado(0, 0));
        assertEquals(0, parcial.potenciado(0, 5));
        assertEquals(25, parcial.potenciado(5, 2));
        assertEquals(8, parcial.potenciado(2, 3));
    }

    @Test
    public void testPotenciadoNegativo() {
        Exception e = assertThrows(Exception.class, () -> {
            parcial.potenciado(5, -1);
        });
        assertEquals("El exponente no puede ser negativo", e.getMessage());
    }

    @Test
    public void testPotenciadoOverflow() {
        Exception e = assertThrows(Exception.class, () -> {
            parcial.potenciado(2, 31);
        });
        assertEquals("El resultado supera el limite de enteros", e.getMessage());
    }
}   

