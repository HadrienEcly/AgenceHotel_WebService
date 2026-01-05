package HadrienClement.agence_server.metier;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Agence {

    private String nom;

    //Accesseurs
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

//Constructeur

    public Agence(String nom) {
        this.nom = nom;
    }

}
