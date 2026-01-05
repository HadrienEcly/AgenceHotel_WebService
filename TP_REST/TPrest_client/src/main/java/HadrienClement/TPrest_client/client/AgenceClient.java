package HadrienClement.TPrest_client.client;
import HadrienClement.TPrest_client.dto.HotelDTO;
import HadrienClement.TPrest_client.dto.HotelDispoDTO;
import HadrienClement.TPrest_client.metier.Ville;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AgenceClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String AGENCE_SERVER_URL = "http://localhost:8090";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;


    public String getNom(){
        String url = AGENCE_SERVER_URL + "/agence";
        return restTemplate.getForObject(url,String.class);
    }

    public List<HotelDispoDTO> checkDisponibilite(
            Ville ville,
            int nbrLits,
            LocalDate dateD,
            LocalDate dateF) {

        String url = AGENCE_SERVER_URL +
                "/agence/dispo?ville=" + ville +
                "&nbrLits=" + nbrLits +
                "&dateD=" + dateD.format(FORMATTER) +
                "&dateF=" + dateF.format(FORMATTER);

        ResponseEntity<List<HotelDispoDTO>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );
        System.out.println("Demande de dispos à " + url);
        return response.getBody();
    }

    public boolean reserve(HotelDTO hotel, int nbrLits, LocalDate dateD, LocalDate dateF, String client){

        String url = AGENCE_SERVER_URL +
                "/agence/reserve?id=" + hotel.id() +
                "&nbrLits=" + nbrLits +
                "&dateD=" + dateD.format(FORMATTER) +
                "&dateF=" + dateF.format(FORMATTER)+
                "&client=" + client;

        System.out.println("Demande de reservation à " + url);
        return Boolean.TRUE.equals(restTemplate.getForObject(url, Boolean.class));
    }

    }

