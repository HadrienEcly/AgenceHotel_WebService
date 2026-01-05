package HadrienClement.hotel_server.dto;
import HadrienClement.hotel_server.metier.Ville;

public record HotelDTO(long id, String nom, Ville ville) {
}
