package org.daw.atm;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class ClientTest {
    

    @Test
    void setDni_null_llencaExepcio(){
        Client c = new Client();

        try{
            c.setDni(null);
            fail("S'esperava una IllegalArgumentException");
        } catch (IllegalArgumentException e){
            // OK
        }
    }

    @Test
    void setDni_LlargadaIncorrectaMes(){
        Client c = new Client();

        try {
            c.setDni("123456789D");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void setDni_LlargadaIncorrectaMenys(){
        Client c = new Client();

        try {
            c.setDni("12345");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void setDni_TotLletres(){
        Client c = new Client();

        try {
            c.setDni("adbcabcda");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void setDni_TotNumeros(){
        Client c = new Client();

        try {
            c.setDni("123456789");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test

    void setDNI_lletraIncorrecta(){
        Client c = new Client();

        try {
            c.setDni("12312312Z");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void setDNI_Correcte(){
        Client c = new Client();
        c.setDni("12312312K");

    }

    @Test
    void setPin_Null(){
        Client c = new Client();

        try {
            c.setPin(null);
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void setPin_LlargadaIncorrecte(){
        Client c = new Client();

        try {
            c.setPin("12345");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void setPin_AmbLletres(){
        Client c = new Client();

        try {
            c.setPin("adsv");
            fail("S'esperava un IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
        }
    }

    @Test
    void comprovarPin_Bloquejar(){
        Client client = new Client("12312312K", "Franchu", "1234");
        boolean resultat = true;
        boolean bloquejat = false;
        for(int i = 0;i < 3;i++){
            resultat = (client.comprovarPin("1321"));
            bloquejat = client.isBloquejat();
        }
        assertFalse(resultat);
        assertTrue(bloquejat);
    }

    @Test
    void comprovarPin_Correcte(){
        Client client = new Client("12312312K", "Franchu", "1234");
        boolean resultat = false;
        resultat = (client.comprovarPin("1234"));
        assertTrue(resultat);
    }



    @Test 
    void comprovarPin_Incorrecte(){
        Client client = new Client("12312312K", "Franchu", "1234");
        boolean resultat = true;
        resultat = (client.comprovarPin("1214"));
        assertFalse(resultat);
    }
}
