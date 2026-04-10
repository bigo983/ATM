package org.daw.atm;

import java.time.LocalDateTime;

public class Moviment extends Compte{
    
    private LocalDateTime DataHora;
    private TipusMoviment tipusMoviment;
    private String descripcio;
    private double importe;
    // Constructor

    public Moviment(TipusMoviment tipusMoviment, String descripcio, double importe) {
        this.DataHora = LocalDateTime.now();
        this.tipusMoviment = tipusMoviment;
        this.descripcio = descripcio;
        this.importe = importe;
    }
    

    



    

    // Getters Setters
    public LocalDateTime getDataHora() {
        return DataHora;
    }
    

    public void setDataHora(LocalDateTime dataHora) {
        DataHora = dataHora;
    }

    public String getDescripcio() {
        return descripcio;
    }
    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }
    public double getImporte() {
        return importe;
    }
    public void setImporte(double importe) {
        this.importe = importe;
    }


    public TipusMoviment getTipusMoviment() {
        return tipusMoviment;
    }


    public void setTipusMoviment(TipusMoviment tipusMoviment) {
        this.tipusMoviment = tipusMoviment;
    }


    @Override
    public String toString() {
        return "Moviment [DataHora=" + DataHora + ", tipusMoviment=" + tipusMoviment + ", descripcio=" + descripcio
                + ", importe=" + importe + "]";
    }


}
