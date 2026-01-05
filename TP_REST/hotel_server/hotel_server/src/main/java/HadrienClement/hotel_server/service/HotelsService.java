package HadrienClement.hotel_server.service;

import HadrienClement.hotel_server.metier.Chambre;
import HadrienClement.hotel_server.metier.Hotel;
import HadrienClement.hotel_server.metier.Ville;
import HadrienClement.hotel_server.dto.HotelDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class HotelsService {

    private final Map<Long, Hotel> hotels = new HashMap<>();
    private final AtomicLong counter = new AtomicLong();

    // constructeur : on initialise quelques hôtels pour l'exemple
    public HotelsService() {
        List<Hotel> hotelList = new ArrayList<>();

        //Creation des chambres
        Chambre chambre001= new Chambre("001",3,60);
        Chambre chambre002= new Chambre("002",2,30);
        Chambre chambre003= new Chambre("003",4,70);
        Chambre chambre004= new Chambre("004",2,40);
        Chambre chambre005= new Chambre("005",2,40);
        Chambre chambre006= new Chambre("006",4,90);
        Chambre chambre007= new Chambre("007",4,100);
        Chambre chambre008= new Chambre("008",2,120);
        Chambre chambre009= new Chambre("009",3,110);
        Chambre chambre010= new Chambre("010",4,150);
        Chambre chambre011= new Chambre("011",2,40);
        Chambre chambre012= new Chambre("012",4,120);
        Chambre chambre013 = new Chambre("013", 3, 60);
        Chambre chambre014 = new Chambre("014", 2, 50);
        Chambre chambre015 = new Chambre("015", 3, 80);
        Chambre chambre016 = new Chambre("016", 1, 25);
        Chambre chambre017 = new Chambre("017", 2, 35);
        Chambre chambre018 = new Chambre("018", 3, 65);
        Chambre chambre019 = new Chambre("019", 4, 90);
        Chambre chambre020 = new Chambre("020", 2, 55);
        Chambre chambre021 = new Chambre("021", 3, 70);
        Chambre chambre022 = new Chambre("022", 1, 30);
        Chambre chambre023 = new Chambre("023", 2, 45);
        Chambre chambre024 = new Chambre("024", 4, 100);

        ArrayList<Chambre> chambres_list1 = new ArrayList<Chambre>(Arrays.asList(chambre001,chambre002,chambre003,chambre004));
        ArrayList<Chambre> chambres_list2 = new ArrayList<Chambre>(Arrays.asList(chambre008,chambre009,chambre010,chambre005));
        ArrayList<Chambre> chambres_list3 = new ArrayList<Chambre>(Arrays.asList(chambre007,chambre006,chambre011,chambre012));
        ArrayList<Chambre> chambres_list4 = new ArrayList<>(Arrays.asList(chambre013, chambre014, chambre015, chambre016));
        ArrayList<Chambre> chambres_list5 = new ArrayList<>(Arrays.asList(chambre017, chambre018, chambre019, chambre020));
        ArrayList<Chambre> chambres_list6 = new ArrayList<>(Arrays.asList(chambre021, chambre022, chambre023, chambre024));


        hotelList.add(new Hotel("Hilton Paris Opéra", Ville.PARIS, new ArrayList<>(chambres_list1)));
        hotelList.add(new Hotel("Mercure Paris Chatelet", Ville.PARIS, new ArrayList<>(chambres_list2)));
        hotelList.add(new Hotel("Sofitel Marseille Prado", Ville.MARSEILLE, new ArrayList<>(chambres_list3)));
        hotelList.add(new Hotel("Novotel Marseille Vieux-Port", Ville.MARSEILLE, new ArrayList<>(chambres_list4)));
        hotelList.add(new Hotel("Radisson Blu Lyon", Ville.LYON, new ArrayList<>(chambres_list5)));
        hotelList.add(new Hotel("Mercure Lyon Centre", Ville.LYON, new ArrayList<>(chambres_list6)));

        // Remplir le map avec des IDs uniques
        for (Hotel h : hotelList) {
            long id = counter.incrementAndGet();
            hotels.put(id, h);
        }
    }

    // méthode pour récupérer tous les hôtels en DTO
    public List<HotelDTO> getAllHotels() {
        List<HotelDTO> dtos = new ArrayList<>();
        for (Map.Entry<Long, Hotel> entry : hotels.entrySet()) {
            dtos.add(new HotelDTO(entry.getKey(), entry.getValue().getNom(), entry.getValue().getLocalisation()));
        }
        return dtos;
    }

    // Vérifier la disponibilité
    public boolean isAvailable(long id, int nbrLits, LocalDate dateD, LocalDate dateF) {
        Hotel hotel = hotels.get(id);
        if (hotel == null) return false;
        return hotel.rechercherDispo(nbrLits, dateD, dateF);
    }

    // Réserver une chambre
    public boolean reserve(long id, int nbrLits, LocalDate dateD, LocalDate dateF, String client) {
        Hotel hotel = hotels.get(id);
        if (hotel == null) return false;
        return hotel.reserver(nbrLits, dateD, dateF, client);
    }

}

