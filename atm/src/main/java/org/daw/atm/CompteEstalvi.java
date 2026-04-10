package org.daw.atm;

public class CompteEstalvi extends Compte{
    
    private double saldoMinim;

    // constructor
    
    public CompteEstalvi(double saldo, double saldoMinim) {
        super(saldo);
        if (saldo < saldoMinim) throw new IllegalArgumentException("El saldo a de ser major a el saldo minim imposat");
        this.saldoMinim = saldoMinim;
    }
    
    public CompteEstalvi() {
        saldoMinim = 3000;
    }
    





    // Getters
    public double getSaldoMinim() {
        return saldoMinim;
    }


    // Setters
    public void setSaldoMinim(double saldoMinim) {
        this.saldoMinim = saldoMinim;
    }

    
    // metodes
    @Override
    public boolean retirar(double quantitat){
        if (quantitat <= 0) return false;
        if(saldo-saldoMinim <= 0)return false;

        if (saldo-saldoMinim >= quantitat){
            Moviment moviment = new Moviment(TipusMoviment.RETIRADA, "S'ha fet una retirada", quantitat);
            moviments.add(moviment);
            saldo -= quantitat;
            return true;
        } else{
            return false;
        }
    }

    @Override
    public String toString() {
        return "CompteEstalvi [saldoMinim=" + saldoMinim + ", numero=" + numero + ", saldo=" + saldo + ", titular="
                + titular + ", interesAnual=" + interesAnual + "]";
    }

    
}
