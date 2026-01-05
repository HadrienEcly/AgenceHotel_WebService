package HadrienClement.agence_server.dto;
import HadrienClement.agence_server.metier.Ville;

public record HotelDTO(long id, String nom, Ville ville) {
}
