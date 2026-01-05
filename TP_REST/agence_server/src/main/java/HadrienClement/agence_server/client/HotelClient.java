package HadrienClement.agence_server.client;

import HadrienClement.agence_server.dto.HotelDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class HotelClient {
    //Permet de récuperer les infos publiés pas les hotels et d'appeler les methodes grace a l'url

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String HOTEL_SERVER_URL = "http://localhost:8080";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public List<HotelDTO> getHotels() {

        String url = HOTEL_SERVER_URL + "/hotels";
        System.out.println(url);

        return Arrays.asList(
                Objects.requireNonNull(restTemplate.getForObject(
                        HOTEL_SERVER_URL + "/hotels",
                        HotelDTO[].class
                ))
        );
    }

    public boolean checkDisponibilite(long hotelId, int nbrLits,
                                      LocalDate dateD, LocalDate dateF) {
        String url = HOTEL_SERVER_URL +
                "/hotels/" + hotelId +
                "/dispo?nbrLits=" + nbrLits +
                "&dateD=" + dateD.format(FORMATTER) +
                "&dateF=" + dateF.format(FORMATTER);

        System.out.println(url);
        return Boolean.TRUE.equals(restTemplate.getForObject(url, Boolean.class));
    }

    public boolean reserve(long hotelId, int nbrLits, LocalDate dateD, LocalDate dateF, String client) {

        String url = HOTEL_SERVER_URL +
                "/hotels/" + hotelId +
                "/dispo?nbrLits=" + nbrLits +
                "&dateD=" + dateD.format(FORMATTER) +
                "&dateF=" + dateF.format(FORMATTER) +
                "&client=" + client;
        System.out.println(url);
        return Boolean.TRUE.equals(restTemplate.getForObject(url, Boolean.class));
    }
}
