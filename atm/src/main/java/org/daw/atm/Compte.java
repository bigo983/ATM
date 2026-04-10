package org.daw.atm;

import java.util.ArrayList;
import java.util.Objects;

public class Compte {
    

    // Atributs de la classe
    protected String numero;
    protected double saldo;
    protected Client titular;
    protected double interesAnual;
    protected ArrayList<Moviment> moviments = new ArrayList<>();

    private static int comptador = 1;
    private static final String prefix = "ES001-1111-1";


    public ArrayList<Moviment> getMoviments() {
        return moviments;
    }



    // Constructor funciona que quan fas un new Compte s'inicialitzen els atributs especificats al constructor    
    public Compte(){
        numero = prefix+comptador;
        comptador++;
    }

    // public Compte(Client titular) {
    //     this();
    //     this.titular = Objects.requireNonNull(titular, "El titular no pot ser null");
    // }

    public Compte(double saldo) {
            //this.numero = numero;
            numero = prefix+comptador;
            comptador++;
            this.saldo = saldo;
    }

    // public Compte(Client titular, double saldo) {
    //     this(saldo);
    //     this.titular = Objects.requireNonNull(titular, "El titular no pot ser null");
    // }
    // getters i setters
    // serveixen per accedir i modificar els atributs privats
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
    // this.numero se refiereix a l'atribut de la classe
    // numero es el paràmetre del mètode
        this.numero = numero;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public Client getTitular() {
        return titular;
    }

    public void setTitular(Client titular) {
        this.titular = titular;
    }


    
    @Override
    public String toString() {
        return "Compte [numero=" + numero + ", saldo=" + saldo + ", titular=" + titular + ", interesAnual="
                + interesAnual + "]";
    }

    public double getInteresAnual() {
        return interesAnual;
    }
    public void setInteresAnual(double interesAnual) {
        this.interesAnual = interesAnual;
    }


    public void calcularInteresAnual() {
        this.saldo += this.interesAnual / 100 * this.saldo;
    }

    public void ingressar(double quantitat){
        if (quantitat > 0) {
            this.saldo += quantitat;
        }
        Moviment moviment = new Moviment(TipusMoviment.INGRES, "S'ha fet un ingres", quantitat);
        moviments.add(moviment);
    }

    public boolean retirar(double quantitat){
        
        if (saldo >= quantitat && quantitat > 0){
            Moviment moviment = new Moviment(TipusMoviment.RETIRADA, "S'ha fet una retirada", quantitat);
            moviments.add(moviment);
            saldo -= quantitat;
            return true;
        } else{
            System.out.println("Error no hi ha saldo suficient");
            return false;
        }
    }
    

    public boolean transferencia(Compte c,double quantitat){
        if(quantitat <= 0) return false;
        boolean comprobacion = retirar(quantitat);
        if (comprobacion){
            Moviment moviment = new Moviment(TipusMoviment.TRANSFERENCIA, "S'ha fet una transferencia", quantitat);
            moviments.add(moviment);
            c.ingressar(quantitat);
            return true;
        }
        return false;    
    }
}
