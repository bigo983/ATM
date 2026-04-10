package org.daw.atm;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        boolean menu =  false;
        Caixer caixer = new Caixer();
        String dni, PIN;
        boolean correcte;
        do {
            System.out.println("Entra el teu dni:");
            dni = teclat.next();
            System.out.println("Entra el teu PIN:");
            PIN = teclat.next();
            correcte = caixer.login(dni, PIN);
            if (!correcte) {
                System.out.println("Error torna a intentar-ho");
            }
        } while (!correcte);
        menu = true;
        // Fins que no sigue correcte demanar dades
caixer.mostrarSaldo("1111", "13627328N");
caixer.mostrarComptes("1111", "13627328N");
        while (menu) {
            System.out.println("0 Sortir");
            System.out.println("1 Ingressar");
            System.out.println("2 Retirar");
            System.out.println("3 Consultar les meves comptes");
            System.out.println("4 Consultar el saldo de la meva compte");
            System.out.println("5 Fer una transferencia");
            int eleccio = teclat.nextInt();
            switch (eleccio) {
                case 0:
                    menu = false;
                    break;
                case 1:
                    System.out.println("Quin es el teu numero de compte? EX: ESXXX-XXXX-X");
                    String numero = teclat.next();
                    System.out.println("Introdueix quantitat a ingressar");
                    double quantitat = teclat.nextDouble();
                    boolean ingressat = caixer.ingressar(numero, quantitat);
                    if(ingressat)System.out.println("Ingressat!");
                    while (!ingressat) {
                        System.out.println("Quin es el teu numero de compte? EX: ESXXX-XXXX-X");
                        numero = teclat.next();
                        System.out.println("Introdueix quantitat a ingressar");
                        quantitat = teclat.nextDouble();
                        ingressat = caixer.ingressar(numero, quantitat);
                        if(ingressat)System.out.println("Ingressat!");
                    }
                    break;
                case 2:
                    System.out.println("Quin es el teu numero de compte? EX: ESXXX-XXXX-X");
                    numero = teclat.next();
                    System.out.println("Introdueix quantitat a retirar");
                    quantitat = teclat.nextDouble();
                    boolean retirat = caixer.retirar(numero,quantitat,PIN,dni);
                    if(retirat)System.out.println("Retirat!");
                    while (!retirat) {
                        System.out.println("Quin es el teu numero de compte? EX: ESXXX-XXXX-X");
                        numero = teclat.next();
                        System.out.println("Introdueix quantitat a retirar");
                        quantitat = teclat.nextDouble();
                        retirat = caixer.retirar(numero,quantitat,PIN,dni);
                        if(retirat)System.out.println("Retirat!");
                    }
                    break;
                case 3:
                    caixer.mostrarComptes(PIN, dni);
                    break;
                case 4:
                    caixer.mostrarSaldo(PIN, dni);
                    break;
                case 5:
                    System.out.println("Quin es el teu numero de compte? EX: ESXXX-XXXX-X");
                    numero = teclat.next();
                    System.out.println("Quina es la compte a que li vols transferir? EX: ESXXX-XXXX-X");
                    String numeroCompteTransferir = teclat.next();
                    System.out.println("Introdueix la quantitat a transferir");
                    quantitat = teclat.nextDouble();
                    boolean transferit = caixer.transferencia(numero,numeroCompteTransferir,quantitat,PIN,dni);
                    if(transferit)System.out.println("Transferit!");
                    while (!transferit) {
                        System.out.println("Quin es el teu numero de compte? EX: ESXXX-XXXX-X");
                        numero = teclat.next();
                        System.out.println("Quina es la compte a que li vols transferir? EX: ESXXX-XXXX-X");
                        numeroCompteTransferir = teclat.next();
                        System.out.println("Introdueix la quantitat a transferir");
                        quantitat = teclat.nextDouble();
                        transferit = caixer.transferencia(numero,numeroCompteTransferir,quantitat,PIN,dni);
                        if(transferit)System.out.println("Transferit!");
                    }
                    break;
                default:
                    System.out.println("Opcio no valida");
                    break;
            }
        }
        caixer.mostrarSaldo("1111", "13627328N");


        // Nomes es pot retirar d'un compte que pertany a client
        // CompteCorrent cc = new CompteCorrent();
        // System.out.println(cc.getNumero());
        // cc.ingressar(400);
        // cc.retirar(450);
        // System.out.println(cc.getSaldo());
        // System.out.println(cc);

        // CompteCorrent cc2 = new CompteCorrent(500,100);
        // System.out.println(cc2.getNumero());
        // cc2.ingressar(400);
        // cc2.retirar(1001);//no puc
        // System.out.println(cc2.getSaldo());
        // System.out.println(cc2);

        // CompteEstalvi ce = new CompteEstalvi(1500,1000);
        // System.out.println(ce.getNumero());
        // ce.ingressar(500);
        
        // if (ce.retirar(999)) { // amb 1000 no puc
        //     System.out.println("Retirada correcta");
        // } else{
        //     System.out.println("Error saldo insuficient");
        // }
        // System.out.println(ce.getSaldo());
        // System.out.println(ce);

        // Banc Banc = new Banc("Banc Daw");
        // Client cli = Banc.validar("13627328N","1111");
        // if(cli!= null){
        //     System.out.println("Client Validat");
        //     System.out.println(cli.getNom());
        // }
        
        //System.out.println(Banc.getNom());
        // Client[] clients = new Client[5];
        // clients[0] = new Client("13627328N", "Juanlu", "1111");
        // clients[1] = new Client("53035320B", "Adolfo", "2222");
        // clients[2] = new Client("59066327G", "Franchu", "3333");
        // clients[3] = new Client("00859604W", "Walid", "4444");
        // clients[4] = new Client("24218462Z", "Biel", "5555");
        // for(Client cli: clients)
        //     System.out.println(cli.getNom());
    
        // Compte[] comptes = new Compte[10];
        // comptes[0] = new Compte(10);
        // comptes[1] = new Compte(234);
        // comptes[2] = new Compte(542);
        // comptes[3] = new Compte(561);
        // comptes[4] = new Compte(24444);
        // comptes[5] = new Compte(199);
        // comptes[6] = new Compte(1000);
        // comptes[7] = new Compte(320);
        // comptes[8] = new Compte(60);
        // comptes[9] = new Compte(90);

        // comptes[0].setTitular(clients[0]);
        // comptes[1].setTitular(clients[1]);
        // comptes[2].setTitular(clients[2]);
        // comptes[3].setTitular(clients[4]);
        // comptes[4].setTitular(clients[4]);
        // comptes[5].setTitular(clients[4]);
        // comptes[6].setTitular(clients[3]);
        // comptes[7].setTitular(clients[1]);
        // comptes[8].setTitular(clients[0]);
        // comptes[9].setTitular(clients[0]);


        // for (Compte com: comptes){
        //     System.out.println(com.getNumero() + " " + com.getTitular().getDni());
        // }
       // Compte compte1 = new Compte();
        //compte1.setTitular(client1);

        //System.out.println(compte1.getNumero());
        //System.out.println(compte1.getTitular().getNom());

        //Compte compte2 = new Compte();
        //compte2.setTitular(client2);
        //Compte c1 = new Compte();
        // System.out.println(c1.getNumero());
        // // c1.numero = "ES1234567890";
        // //c1.setNumero("ES1234567890");
        // // c1.saldo = 1500.50;
        // //c1.setSaldo(1500.50);
        // // c1.titular = "Biel";
        // c1.setTitular("Biel");
        // // c1.interesAnual = 1.5;
        // c1.setInteresAnual(1.5);

        // c1.ingressar(100);
        // c1.retirar(50);
        // c1.calcularInteresAnual();
        // System.out.println(c1.getSaldo());
        
        // Compte c2 = new Compte();
        // System.out.println(c2.getNumero());
        // // c1.numero = "ES0987654321";
        // //c2.setNumero("ES0987654321");
        // // c1.saldo = 2000.50;
        // //c2.setSaldo(2000.50);
        // // c1.titular = "Walid";
        // c2.setTitular("Walid");
        // // c1.interesAnual = 2.5;
        // c2.setInteresAnual(2.5);
        
        // Compte c3;
        // c3 = c1; // Assignem la referencia de c1 a c3
        // // c3.saldo = 0; // Modifiquem el saldo a traves de c3
        
        // Compte c4 = new Compte(130);
        // System.out.println(c4.getNumero());
        // c1.transferencia(c2, 50);
        // System.out.println(c1.getSaldo());

        // try {
        //     Client cl1 = new Client("39999E", "Walid", "4122");
        //     cl1.setPin("2222");
        //     cl1.setDni("39982983D");
            
        // } catch (Exception e) {
        //     System.out.println(e.getMessage());
        //     System.out.println(e.getMessage());

        // }
        // try {
            
        // } catch (Exception e) {
        // }
        // Banc.mostrarComptes();
    }
}