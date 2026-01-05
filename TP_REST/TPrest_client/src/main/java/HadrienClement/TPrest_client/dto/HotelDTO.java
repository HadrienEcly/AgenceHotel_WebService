package HadrienClement.TPrest_client.dto;
import HadrienClement.TPrest_client.metier.Ville;

public record HotelDTO(long id, String nom, Ville ville) {
    public String toString(){
        return nom;
    }
}
