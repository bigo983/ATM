package org.daw.atm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class BancTest {

    private Compte[] obtenirComptes(Banc banc) {
        try {
            Field field = Banc.class.getDeclaredField("comptes");
            field.setAccessible(true);
            return (Compte[]) field.get(banc);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("No s'han pogut obtenir els comptes del banc", e);
        }
    }

    private Compte obtenirCompteBase(Compte[] comptes, int index) {
        if (comptes == null) {
            throw new IllegalArgumentException("La llista de comptes no pot ser null");
        }

        List<Compte> comptesBase = new ArrayList<>();
        for (Compte compte : comptes) {
            if (compte != null && compte.getClass().equals(Compte.class)) {
                comptesBase.add(compte);
            }
        }

        if (index < 0 || index >= comptesBase.size()) {
            throw new IndexOutOfBoundsException("Index de compte base fora de rang: " + index);
        }

        return comptesBase.get(index);
    }

    @Test
    void validarClientCorrecte() {
        Banc banc = new Banc("BancTest");

        Client clientCorrecte = banc.validar("13627328N", "1111");
        assertNotNull(clientCorrecte);
    }

    @Test
    void validarClientPinIncorrecte() {
        Banc banc = new Banc("BancTest");

        Client clientPinIncorrecte = banc.validar("13627328N", "9999");
        assertNull(clientPinIncorrecte);
    }

    @Test
    void validarClientDniIncorrecte() {
        Banc banc = new Banc("BancTest");

        Client clientDniIncorrecte = banc.validar("00000000T", "1111");
        assertNull(clientDniIncorrecte);
    }

    @Test
    void validarClientPinNull() {
        Banc banc = new Banc("BancTest");

        Client clientPinNull = banc.validar("13627328N", null);
        assertNull(clientPinNull);
    }

    @Test
    void validarClientDniNull() {
        Banc banc = new Banc("BancTest");

        assertThrows(NullPointerException.class, () -> banc.validar(null, "1111"));
    }

    @Test
    void ingressarCompteNoExisteix() {
        Banc banc = new Banc("BancTest");
        boolean resultat = banc.ingressarCompte("ES001-1111-199999", 100);
        assertFalse(resultat);
    }

    @Test
    void ingressarCompteQuantitatNegativa() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte compte = obtenirCompteBase(comptes, 0);

        double saldoInicial = compte.getSaldo();
        boolean resultat = banc.ingressarCompte(compte.getNumero(), -50);

        assertTrue(resultat);
        assertEquals(saldoInicial, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());
        assertEquals(TipusMoviment.INGRES, compte.getMoviments().get(0).getTipusMoviment());
        assertEquals(-50, compte.getMoviments().get(0).getImporte());
    }

    @Test
    void ingressarCompteCorrecte() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte compte = obtenirCompteBase(comptes, 0);

        double saldoInicial = compte.getSaldo();
        boolean resultat = banc.ingressarCompte(compte.getNumero(), 150);

        assertTrue(resultat);
        assertEquals(saldoInicial + 150, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());
        assertEquals(TipusMoviment.INGRES, compte.getMoviments().get(0).getTipusMoviment());
        assertEquals(150, compte.getMoviments().get(0).getImporte());
    }

    @Test
    void retirarCompteNoExisteix() {
        Banc banc = new Banc("BancTest");
        boolean resultat = banc.retirarCompte("ES001-1111-199999", 100, "0000", "13627328N");
        assertFalse(resultat);
    }

    @Test
    void retirarCompteQuantitatNegativa() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte compte = obtenirCompteBase(comptes, 0);
        String dni = compte.getTitular().getDni();

        double saldoInicial = compte.getSaldo();

        boolean resultatNegatiu = banc.retirarCompte(compte.getNumero(), -25, "0000", dni);
        assertFalse(resultatNegatiu);
        assertEquals(saldoInicial, compte.getSaldo());
        assertEquals(0, compte.getMoviments().size());
    }

    @Test
    void retirarCompteQuantitatExcessiva() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte compte = obtenirCompteBase(comptes, 0);
        String dni = compte.getTitular().getDni();

        double saldoInicial = compte.getSaldo();

        boolean resultatExces = banc.retirarCompte(compte.getNumero(), saldoInicial + 1, "0000", dni);
        assertFalse(resultatExces);
        assertEquals(saldoInicial, compte.getSaldo());
        assertEquals(0, compte.getMoviments().size());
    }

    @Test
    void retirarCompteCorrecte() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte compte = obtenirCompteBase(comptes, 0);
        String dni = compte.getTitular().getDni();

        boolean resultat = banc.retirarCompte(compte.getNumero(), 50, "0000", dni);

        assertTrue(resultat);
        assertEquals(50, compte.getSaldo());
        assertEquals(1, compte.getMoviments().size());
        assertEquals(TipusMoviment.RETIRADA, compte.getMoviments().get(0).getTipusMoviment());
        assertEquals(50, compte.getMoviments().get(0).getImporte());
    }

    @Test
    void transferenciaCompteOrigenNoExisteix() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte desti = obtenirCompteBase(comptes, 0);
        boolean resultat = banc.transferenciaCompte("ES001-1111-199999", desti.getNumero(), 50, "0000",
                desti.getTitular().getDni());
        assertFalse(resultat);
    }

    @Test
    void transferenciaCompteDestiNoExisteix() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte origen = obtenirCompteBase(comptes, 1);
        boolean resultat = banc.transferenciaCompte(origen.getNumero(), "ES001-1111-199999", 50, "0000",
                origen.getTitular().getDni());
        assertFalse(resultat);
    }

    @Test
    void transferenciaQuantitatNegativa() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte origen = obtenirCompteBase(comptes, 1);
        Compte desti = obtenirCompteBase(comptes, 0);
        String dni = origen.getTitular().getDni();

        double saldoOrigen = origen.getSaldo();

        boolean resultatNegatiu = banc.transferenciaCompte(origen.getNumero(), desti.getNumero(), -10, "0000", dni);
        assertFalse(resultatNegatiu);
        assertEquals(saldoOrigen, origen.getSaldo());
        assertEquals(0, origen.getMoviments().size());
        assertEquals(0, desti.getMoviments().size());
    }

    @Test
    void transferenciaQuantitatNoDisponible() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte origen = obtenirCompteBase(comptes, 1);
        Compte desti = obtenirCompteBase(comptes, 0);
        String dni = origen.getTitular().getDni();

        double saldoOrigen = origen.getSaldo();

        boolean resultatExces = banc.transferenciaCompte(origen.getNumero(), desti.getNumero(), saldoOrigen + 1,
                "0000", dni);
        assertFalse(resultatExces);
        assertEquals(saldoOrigen, origen.getSaldo());
        assertEquals(0, origen.getMoviments().size());
        assertEquals(0, desti.getMoviments().size());
    }

    @Test
    void transferenciaCorrecta() {
        Banc banc = new Banc("BancTest");
        Compte[] comptes = obtenirComptes(banc);
        Compte origen = obtenirCompteBase(comptes, 1);
        Compte desti = obtenirCompteBase(comptes, 0);
        String dni = origen.getTitular().getDni();

        double saldoOrigen = origen.getSaldo();
        double saldoDesti = desti.getSaldo();

        boolean resultat = banc.transferenciaCompte(origen.getNumero(), desti.getNumero(), 50, "0000", dni);

        assertTrue(resultat);
        assertEquals(saldoOrigen - 50, origen.getSaldo());
        assertEquals(saldoDesti + 50, desti.getSaldo());
        assertEquals(2, origen.getMoviments().size());
        assertEquals(1, desti.getMoviments().size());
        assertEquals(TipusMoviment.RETIRADA, origen.getMoviments().get(0).getTipusMoviment());
        assertEquals(TipusMoviment.TRANSFERENCIA, origen.getMoviments().get(1).getTipusMoviment());
        assertEquals(TipusMoviment.INGRES, desti.getMoviments().get(0).getTipusMoviment());
    }
}
