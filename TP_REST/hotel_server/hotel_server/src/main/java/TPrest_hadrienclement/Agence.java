package TPrest_hadrienclement;

import HadrienClement.hotel_server.metier.Hotel;
import HadrienClement.hotel_server.metier.Ville;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Agence {

    private String nom;
    private ArrayList<Hotel> hotels;

    //Accesseurs
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public ArrayList<Hotel> getHotels() {
        return hotels;
    }
//Constructeur

    public Agence(String nom, ArrayList<Hotel> hotels) {
        this.nom = nom;
        this.hotels = new ArrayList<Hotel>(hotels);
    }

    //Methodes
    public HashMap<Hotel, Boolean> rechercherDispo(Ville ville, int nbrLits, LocalDate dateD, LocalDate dateF){
        HashMap<Hotel, Boolean> hotel_avec_dispo = new HashMap<Hotel, Boolean>();
        //Populate hashmap
        for (Hotel hotel : hotels){
            if (hotel.getLocalisation() != ville){
                hotel_avec_dispo.put(hotel,false);
            }
            else{
                hotel_avec_dispo.put(hotel,hotel.rechercherDispo(nbrLits,dateD,dateF));
            }
        }
        return hotel_avec_dispo;
    }

    public boolean reserver(Hotel hotel, int nbrLits, LocalDate dateD, LocalDate dateF, String client) {
        return hotel.reserver(nbrLits,dateD,dateF,client);
    }

}
