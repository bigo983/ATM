package org.daw.atm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CompteEstalviTest {

    @Test
    void TestRetirarCorrecte() {
        CompteEstalvi compte = new CompteEstalvi(4000, 3000);
        boolean resultat = compte.retirar(500);
        assertTrue(resultat);
        assertEquals(3500, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());

        Moviment moviment = compte.getMoviments().get(0);
        assertEquals(TipusMoviment.RETIRADA, moviment.getTipusMoviment());
        assertEquals(500, moviment.getImporte());
    }

    @Test
    void TestRetirarQuantitatIncorrecta() {
        CompteEstalvi compte = new CompteEstalvi(4000, 3000);

        boolean resultatNegatiu = compte.retirar(-50);
        assertFalse(resultatNegatiu);
        assertEquals(4000, compte.getSaldo());
        assertEquals(0, compte.getMoviments().size());

        boolean resultatMassa = compte.retirar(1500);
        assertFalse(resultatMassa);
        assertEquals(4000, compte.getSaldo());
        assertEquals(0, compte.getMoviments().size());
    }

    @Test
    void IngressarCorrecte() {
        CompteEstalvi compte = new CompteEstalvi(3000, 3000);
        compte.ingressar(100);
        assertEquals(3100, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());

        Moviment moviment = compte.getMoviments().get(0);
        assertEquals(TipusMoviment.INGRES, moviment.getTipusMoviment());
        assertEquals(100, moviment.getImporte());
    }

    @Test
    void IngressarIncorrecte() {
        CompteEstalvi compte = new CompteEstalvi(3000, 3000);
        compte.ingressar(-100);
        assertEquals(3000, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());

        Moviment moviment = compte.getMoviments().get(0);
        assertEquals(TipusMoviment.INGRES, moviment.getTipusMoviment());
        assertEquals(-100, moviment.getImporte());
    }

    @Test
    void transferenciaCorrecte() {
        CompteEstalvi compte1 = new CompteEstalvi(4000, 3000);
        CompteEstalvi compte2 = new CompteEstalvi(5000, 3000);
        compte1.transferencia(compte2, 500);
        assertEquals(5500, compte2.getSaldo());
        assertEquals(2, compte1.getMoviments().size());
        assertEquals(1, compte2.getMoviments().size());

        Moviment movimentRetirada = compte1.getMoviments().get(0);
        assertEquals(TipusMoviment.RETIRADA, movimentRetirada.getTipusMoviment());
        assertEquals(500, movimentRetirada.getImporte());

        Moviment movimentTransferencia = compte1.getMoviments().get(1);
        assertEquals(TipusMoviment.TRANSFERENCIA, movimentTransferencia.getTipusMoviment());
        assertEquals(500, movimentTransferencia.getImporte());

        Moviment movimentIngres = compte2.getMoviments().get(0);
        assertEquals(TipusMoviment.INGRES, movimentIngres.getTipusMoviment());
        assertEquals(500, movimentIngres.getImporte());
    }

    @Test
    void transferenciaIncorrecte() {
        CompteEstalvi compte1 = new CompteEstalvi(3000, 3000);
        CompteEstalvi compte2 = new CompteEstalvi(5000, 3000);
        compte1.transferencia(compte2, 100);
        assertEquals(5000, compte2.getSaldo());
        assertEquals(0, compte1.getMoviments().size());
        assertEquals(0, compte2.getMoviments().size());
    }

    @Test
    void movimentsCorrecte() {
        CompteEstalvi compte1 = new CompteEstalvi(4000, 3000);
        CompteEstalvi compte2 = new CompteEstalvi(5000, 3000);
        compte1.transferencia(compte2, 500);
        assertEquals(2, compte1.getMoviments().size());

        Moviment movimentRetirada = compte1.getMoviments().get(0);
        assertEquals(TipusMoviment.RETIRADA, movimentRetirada.getTipusMoviment());
        assertEquals(500, movimentRetirada.getImporte());

        Moviment movimentTransferencia = compte1.getMoviments().get(1);
        assertEquals(TipusMoviment.TRANSFERENCIA, movimentTransferencia.getTipusMoviment());
        assertEquals(500, movimentTransferencia.getImporte());
    }
}
