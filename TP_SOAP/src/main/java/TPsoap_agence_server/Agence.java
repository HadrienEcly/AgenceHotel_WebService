package TPsoap_agence_server;



import TPsoap_hotels_server.Hotel;
import client.hotels.ServiceWebHotel;
import client.hotels.Ville;
import jakarta.jws.WebService;

import javax.xml.datatype.XMLGregorianCalendar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Les ServiceWebHotel ne passent pas en XML, j'ai donc crée une "coquille vide" d'hotel avec juste ses infos/attributs
// mais pas ses methodes, le but d'agence et d'avoir des methodes qui ont en signature cette coquille d'infos qui ira chez le client
// mais transforme cette coquille vide en sa version port (donc la version d'hotel distribué avec ses vraies méthodes) pour les appeler
// et checker si une reservation est possible et pouvoir reserver une chambre.


@WebService(endpointInterface="TPsoap_agence_server.ServiceWebAgence")
public class Agence implements ServiceWebAgence{

    private String nom;
    private ArrayList<ServiceWebHotel> hotels;
    private ArrayList<HotelInfo> hotels_infos;

    //Accesseurs
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public ArrayList<ServiceWebHotel> getHotels() {
        return hotels;
    }


//    public List<HotelInfo> getHotelsInfos() {
//        List<HotelInfo> hotel_list = new ArrayList<HotelInfo>(hotels_infos);
//        return hotel_list;
//    }
//Constructeur

    public Agence(String nom, ArrayList<ServiceWebHotel> hotels) {
        this.nom = nom;
        this.hotels = new ArrayList<ServiceWebHotel>(hotels);
        this.hotels_infos = new ArrayList<HotelInfo>();
        for (ServiceWebHotel h_port : hotels){
            hotels_infos.add(convertir(h_port));
        }




    }

    //Methodes
    public List<HotelInfo> rechercherDispoAgence(Ville ville, int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF){
        List<HotelInfo> hotel_avec_dispo = new ArrayList<HotelInfo>();

        //Populate hashmap qui va etre retourne

        for (HotelInfo hotel : hotels_infos){
            if (hotel.getLocalisation() != ville){
                hotel.setDisponible(false);
                hotel_avec_dispo.add(hotel);
            }
            else{
                //Transforme l'hotel en sa version port et check sa dispo,
                // met dans la hashmap l'instance hotelInfo + si il est dispo ou pas
                ServiceWebHotel port_hotel = getPortFromInfo(hotel);
                hotel.setDisponible(port_hotel.rechercherDispo(nbrLits,dateD,dateF));
                hotel_avec_dispo.add(hotel);
            }
        }
        return hotel_avec_dispo;
    }
    public boolean reserverAgence(HotelInfo hotel, int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client) {
        ServiceWebHotel hotel_port = getPortFromInfo(hotel);
        return hotel_port.reserver(nbrLits,dateD,dateF,client);
    }
    private HotelInfo convertir(ServiceWebHotel hotel) {
        HotelInfo info = new HotelInfo();
        info.setNom(hotel.getNom());
        info.setLocalisation(hotel.getLocalisation());
        return info;
    }

    private ServiceWebHotel getPortFromInfo(HotelInfo hotelInfo) {

        // Cherche le

        for (ServiceWebHotel port : hotels) {
            if (port.getNom().equals(hotelInfo.getNom()) &&
                    port.getLocalisation().equals(hotelInfo.getLocalisation())) {
                return port;
            }
        }
        return null; // port non trouvé
    }

}
