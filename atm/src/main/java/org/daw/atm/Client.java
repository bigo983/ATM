package org.daw.atm;

import java.util.Objects;

public class Client {
    private String dni;
    private String nom;
    private String pin;
    private int intentsFallits;
    private boolean bloquejat;
    
    // Constructors
    
    public Client() {
    }

    
    public Client(String dni, String nom, String pin) {
        this.setDni(dni);
        this.setNom(nom);
        this.setPin(pin);
        this.bloquejat = false;
        this.intentsFallits = 0;
    }

    // Getters


    public String getDni() {
        return dni;
    }

    public String getNom() {
        return nom;
    }
    public boolean isBloquejat() {
        return bloquejat;
    }


    

    //Setters

    public void setDni(String dni) {
        //00000000A
        // substring(0,8) = "00000000"
        String nums;
        if (dni == null) throw new IllegalArgumentException("El DNI ha de tenir un valor");

        if (dni.length() != 9) throw new IllegalArgumentException("Llargada DNI incorrecta");
        try {
            nums = dni.substring(0,8);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Els primers 8 caracters del DNI han de ser numeros");
        }
        char [] lletres = {'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','C','K','E'};
        if (!Character.isLetter(dni.charAt(8))) throw new NumberFormatException("La ultima posició ha de ser una lletra");
        int numsInt = Integer.parseInt(nums);
        int index =  numsInt % 23;
        char lletraDni = dni.charAt(8);
        char lletraCorrecta = lletres[index];
        if (lletraCorrecta != lletraDni) throw new IllegalArgumentException("Lletra incorrecta");
        this.dni = dni;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPin(String pin)  {
        // Comprobar PIN Correcte
        // Numero 4 Xifres
        // "1234" = 1234
        if (pin == null) throw new IllegalArgumentException("El pin ha de tenir un valor");

        if (pin.length() != 4) throw new IllegalArgumentException("Llargada pin incorrecta");  
        try {
            int num = Integer.parseInt(pin);
            this.pin = pin;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Pin incorrecta");  
        }

    }

    // Metodes
    public boolean comprovarPin(String pinIntroduit){
        if (Objects.equals(this.pin, pinIntroduit)) {
            resetIntents();
            return true;
        }
        intentsFallits++;
        if (intentsFallits == 3) {
            bloquejat = true;
        }
        return false;
    }

    public void resetIntents(){
        intentsFallits = 0;
    }
}
