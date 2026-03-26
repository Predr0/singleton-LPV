package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerMusicaTest {
    @Test
    void deveGarantirInstanciaUnica() {
        PlayerMusica p1 = PlayerMusica.getInstance();
        PlayerMusica p2 = PlayerMusica.getInstance();
        assertSame(p1, p2);
    }
}