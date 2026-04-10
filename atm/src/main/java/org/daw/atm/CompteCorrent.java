package org.daw.atm;

public class CompteCorrent extends Compte{
    
    private double limitDescobert;


    
    public CompteCorrent(double saldo, double limitDescobert) {
        // El super no es pot cridas despres de res sempre ha de ser al principi
        super(saldo);
        this.limitDescobert = limitDescobert;
    }

    public CompteCorrent() {
        limitDescobert = 100;
    }

    // getters
    public double getLimitDescobert() {
        return limitDescobert;
    }

    //setters
    public void setLimitDescobert(double limitDescobert) {
        this.limitDescobert = limitDescobert;
    }

    // Metodes

    @Override
    public String toString() {
        return "CompteCorrent [limitDescobert=" + limitDescobert + "]" + super.toString();
    }

    @Override
    public boolean retirar(double quantitat){

        if (quantitat <= 0) return false;

        if (saldo + limitDescobert >= quantitat ){
            Moviment moviment = new Moviment(TipusMoviment.RETIRADA, "S'ha fet una retirada", quantitat);
            moviments.add(moviment);
            saldo -=quantitat;
            return true;
        } else{
            System.out.println("Error no hi ha saldo suficient");
            return false;
        }
    }

}
