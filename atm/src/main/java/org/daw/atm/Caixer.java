package org.daw.atm;

public class Caixer {
    
    private Banc banc;
    private Client clientConnectat;
    
    
    public Caixer(){
        banc = new Banc("Banc DAW1");
        clientConnectat = null;
    }

    public boolean login(String dni,String PIN){
        if (clientConnectat != null) return false;
        clientConnectat = banc.validar(dni, PIN);
        if (clientConnectat == null) return false;
        return true;
    }


    public boolean ingressar(String numCompte,double quantitat){
        if(clientConnectat == null) return false;
        return banc.ingressarCompte(numCompte, quantitat);
    }

    public boolean retirar(String numCompte, double quantitat, String PIN, String dni){
        return banc.retirarCompte(numCompte, quantitat, PIN, dni);
    }

    public boolean transferencia(String numCompteUser,String numComptetrans,double quantitat, String PIN,String dni){
        return banc.transferenciaCompte(numCompteUser, numComptetrans, quantitat, PIN, dni);
    }

    public void mostrarComptes(String PIN, String dni){
        banc.mostrarComptes(dni, PIN);
    }
    public void mostrarSaldo(String PIN, String dni){
        banc.consultarSaldo(dni, PIN);
    }
}
