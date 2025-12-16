package TPsoap_agence_server;

import client.hotels.Ville;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "HotelInfo")
@XmlType(propOrder = { "nom", "localisation", "disponible" })
@XmlAccessorType(XmlAccessType.FIELD)
public class HotelInfo {

    // Les ServiceWebHotel ne passent pas en XML, j'ai donc crée une "coquille vide" d'hotel avec juste ses infos/attributs
    // On ajoute juste l'attributs disponible qui va stocké le boolean de la disponibilité et l'envoyer au client d'agence

    private String nom;
    private Ville localisation;
    private boolean disponible;

    // Constructeur vide obligatoire pour JAXB
    public HotelInfo() {
    }

    // Getters / Setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Ville getLocalisation() {
        return localisation;
    }

    public void setLocalisation(Ville localisation) {
        this.localisation = localisation;
    }

    public boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return ""+nom;
    }
}