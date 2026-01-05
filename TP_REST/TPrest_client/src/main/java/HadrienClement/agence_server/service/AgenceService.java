package HadrienClement.agence_server.service;

import HadrienClement.agence_server.client.HotelClient;
import HadrienClement.agence_server.dto.HotelDTO;
import HadrienClement.agence_server.metier.Ville;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;

@Service
public class AgenceService {
    private final HotelClient hotelClient;

    public AgenceService(HotelClient hotelCli){
        this.hotelClient = hotelCli;
    }
    public HashMap<HotelDTO, Boolean> rechercherDispo(Ville ville, int nbrLits, LocalDate dateD, LocalDate dateF){
        HashMap<HotelDTO, Boolean> hotel_avec_dispo = new HashMap<HotelDTO, Boolean>();
        //Populate hashmap
        for (HotelDTO hotel : hotelClient.getHotels()){
            if (hotel.ville() != ville){
                hotel_avec_dispo.put(hotel,false);
            }
            else{
                boolean dispo = hotelClient.checkDisponibilite(hotel.id(),nbrLits,dateD,dateF);
                hotel_avec_dispo.put(hotel,dispo);
            }
        }
        return hotel_avec_dispo;
    }
    public boolean reserver(HotelDTO hotel, int nbrLits, LocalDate dateD, LocalDate dateF, String client) {
        return hotelClient.reserve(hotel.id(),nbrLits,dateD,dateF,client);
    }

}
