package HadrienClement.agence_server.service;

import HadrienClement.agence_server.client.HotelClient;
import HadrienClement.agence_server.dto.HotelDTO;
import HadrienClement.agence_server.dto.HotelDispoDTO;
import HadrienClement.agence_server.metier.Ville;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class AgenceService {
    private final HotelClient hotelClient;
    private final String nom;

    public AgenceService(HotelClient hotelCli){
        this.hotelClient = hotelCli;
        this.nom = "Booking";
    }

    public String getNom(){
        return this.nom;
    }

    public List<HotelDispoDTO> rechercherDispo(Ville ville, int nbrLits, LocalDate dateD, LocalDate dateF){
        List<HotelDispoDTO> hotel_avec_dispo = new ArrayList<>();
        //Populate hashmap
        for (HotelDTO hotel : hotelClient.getHotels()){
            if (hotel.ville() != ville){
                hotel_avec_dispo.add(new HotelDispoDTO(hotel, false));
            }
            else{
                boolean dispo = hotelClient.checkDisponibilite(hotel.id(),nbrLits,dateD,dateF);
                hotel_avec_dispo.add(new HotelDispoDTO(hotel, dispo));
            }
        }
        return hotel_avec_dispo;
    }
    public boolean reserver(long id, int nbrLits, LocalDate dateD, LocalDate dateF, String client) {
        System.out.println("Hotel " + id+ " reservé");
        return hotelClient.reserve(id,nbrLits,dateD,dateF,client);
    }

}
