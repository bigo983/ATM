package org.daw.atm;

public class Banc {
    
    private String nom;
    private Client[] clients;
    private Compte[] comptes;


    public Banc(String nom) {
        this.nom = nom;

        clients = new Client[5];
        
        
        clients[0] = new Client("13627328N", "Juanlu", "1111");
        clients[1] = new Client("53035320B", "Adolfo", "2222");
        clients[2] = new Client("59066327G", "Franchu", "3333");
        clients[3] = new Client("00859604W", "Walid", "4444");
        clients[4] = new Client("39982983J", "Biel", "5555");

        comptes = new Compte[10];
        
        comptes[0] = new CompteCorrent(200,100);
        comptes[1] = new CompteCorrent(234,500);
        comptes[2] = new CompteCorrent(542,50);
        comptes[3] = new CompteCorrent(561,900);
        comptes[4] = new Compte(100);
        comptes[5] = new CompteEstalvi(10000,1000);
        comptes[6] = new CompteEstalvi(2500,1000);
        comptes[7] = new CompteEstalvi(500,500);
        comptes[8] = new CompteEstalvi(800,300);
        comptes[9] = new Compte(650);

        // Assignar titulars: cada client té 1 compte corrent i 1 compte estalvi
        for (int i = 0; i < clients.length; i++) {
            comptes[i].setTitular(clients[i]);
            comptes[i + clients.length].setTitular(clients[i]);
        }
    }

        

    public String getNom() {
        return nom;
    }

    private Compte cercarCompte(String numero){
        for (Compte c : comptes) {
            if(c.numero.equals(numero)){
                return c;
            }
            
        }
        return null;
    }
    public Client validar(String dni, String pin){
        for (Client cli : clients) {
            if (dni.equals(cli.getDni())) {
                if (cli.isBloquejat()) return null;
                return cli.comprovarPin(pin) ? cli : null;
                /*if (cli.comprovarPin(pin)) {
                    return cli;
                } else {
                        return null;
                }
                 */
            }
        }
        return null;
    }



    public void IncrementarSaldoMinimComptesEstalvi(){
        for (Compte c : this.comptes) {
            if(c instanceof CompteEstalvi){  // Comprova si c es un objecte tipus CompteEstalvi
                CompteEstalvi ce = (CompteEstalvi)c;
                ce.setSaldoMinim(ce.getSaldoMinim()+1000);
            }
        }
    }
    

    public boolean ingressarCompte(String numCompte,double quantitat){
        Compte c = cercarCompte(numCompte);
        if (c == null) return false;
        c.ingressar(quantitat);
        return true;
    }

    public boolean retirarCompte(String numCompte,double quantitat,String PIN, String dni){
        Compte c = cercarCompte(numCompte);
        if (c == null) return false;
        if (c.getTitular().getDni().equals(dni)){
            return c.retirar(quantitat);
        }
        return false;
    }

    public boolean transferenciaCompte(String numCompteUser,String numComptetrans,double quantitat, String PIN,String dni){
        Compte origen = this.cercarCompte(numCompteUser);
        Compte desti = this.cercarCompte(numComptetrans);
        if (origen != null && desti != null && origen.getTitular().getDni().equals(dni)) {
            return origen.transferencia(desti, quantitat);
        }
        return false;
    }

    public void mostrarComptes(String dni,String PIN){
        Client client = validar(dni, PIN);
        if (client == null) {
            System.out.println("Error");
            return;
        }

        System.out.println("Hola " + client.getNom());
        for (Compte com : comptes) {
            if (dni.equals(com.getTitular().getDni())) {
                System.out.println(com.getNumero());
            }
        }
        
    }
    public void consultarSaldo(String dni, String PIN){
        Client client = validar(dni, PIN);
        double saldo = 0;
        if (client == null) {
            System.out.println("Error");
            return;
        }

        System.out.println("Hola " + client.getNom());
        for (Compte com : comptes) {
            if (dni.equals(com.getTitular().getDni())) {
                saldo += com.getSaldo();
            }
    }
    System.out.println("El teu saldo entre les teves comptes es:" + saldo);
    
}
}
