package org.daw.atm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CompteTest {

    @Test
    void TestRetirarCorrecte(){
        Compte compte = new Compte();
        compte.setSaldo(100);
        boolean resultat = compte.retirar(50);
        assertTrue(resultat);
        assertEquals(50, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());

        Moviment moviment = compte.getMoviments().get(0);
        assertEquals(TipusMoviment.RETIRADA, moviment.getTipusMoviment());
        assertEquals(50, moviment.getImporte());
    }

    @Test
    void TestRetirarQuantitatIncorrecta(){
        Compte compte = new Compte();
        compte.setSaldo(100);
        boolean resultat = compte.retirar(-50);
        assertFalse(resultat);
        assertEquals(100, compte.getSaldo());
        assertEquals(0, compte.getMoviments().size());
        boolean resultatRetirada = compte.retirar(101);
        assertFalse(resultatRetirada);
        assertEquals(0, compte.getMoviments().size());
    }
    
    @Test
    void IngressarCorrecte(){
        Compte compte = new Compte();
        compte.setSaldo(0);
        compte.ingressar(100);
        assertEquals(100, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());

        Moviment moviment = compte.getMoviments().get(0);
        assertEquals(TipusMoviment.INGRES, moviment.getTipusMoviment());
        assertEquals(100, moviment.getImporte());
    }

    @Test
    void IngressarIncorrecte(){
        Compte compte = new Compte();
        compte.setSaldo(0);
        compte.ingressar(-100);
        assertEquals(0, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());

        Moviment moviment = compte.getMoviments().get(0);
        assertEquals(TipusMoviment.INGRES, moviment.getTipusMoviment());
        assertEquals(-100, moviment.getImporte());
    }

    @Test
    void transferenciaCorrecte(){
        Compte compte1 = new Compte();
        Compte compte2 = new Compte();
        compte1.setSaldo(100);
        compte2.setSaldo(200);
        compte1.transferencia(compte2, 100);
        assertEquals(300, compte2.getSaldo());
        assertEquals(2, compte1.getMoviments().size());
        assertEquals(1, compte2.getMoviments().size());

        Moviment movimentRetirada = compte1.getMoviments().get(0);
        assertEquals(TipusMoviment.RETIRADA, movimentRetirada.getTipusMoviment());
        assertEquals(100, movimentRetirada.getImporte());

        Moviment movimentTransferencia = compte1.getMoviments().get(1);
        assertEquals(TipusMoviment.TRANSFERENCIA, movimentTransferencia.getTipusMoviment());
        assertEquals(100, movimentTransferencia.getImporte());

        Moviment movimentIngres = compte2.getMoviments().get(0);
        assertEquals(TipusMoviment.INGRES, movimentIngres.getTipusMoviment());
        assertEquals(100, movimentIngres.getImporte());
    }
    
    @Test
    void transferenciaIncorrecte(){
        Compte compte1 = new Compte();
        Compte compte2 = new Compte();
        compte1.setSaldo(0);
        compte2.setSaldo(200);
        compte1.transferencia(compte2, 100);
        assertEquals(200, compte2.getSaldo());
        assertEquals(0, compte1.getMoviments().size());
        assertEquals(0, compte2.getMoviments().size());
    }

    @Test
    void movimentsCorrecte(){
        Compte compte1 = new Compte();
        Compte compte2 = new Compte();
        compte1.setSaldo(100);
        compte2.setSaldo(200);
        compte1.transferencia(compte2, 100);
        assertEquals(2, compte1.getMoviments().size());

        Moviment movimentRetirada = compte1.getMoviments().get(0);
        assertEquals(TipusMoviment.RETIRADA, movimentRetirada.getTipusMoviment());
        assertEquals(100, movimentRetirada.getImporte());

        Moviment movimentTransferencia = compte1.getMoviments().get(1);
        assertEquals(TipusMoviment.TRANSFERENCIA, movimentTransferencia.getTipusMoviment());
        assertEquals(100, movimentTransferencia.getImporte());
        
    }
}
