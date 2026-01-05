package HadrienClement.TPrest_client;

import HadrienClement.TPrest_client.client.AgenceClient;
import HadrienClement.TPrest_client.dto.HotelDispoDTO;
import HadrienClement.TPrest_client.metier.Ville;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args){
        AgenceClient agenceCli = new AgenceClient();
        ArrayList<HotelDispoDTO> res = (ArrayList<HotelDispoDTO>) agenceCli.checkDisponibilite(Ville.PARIS,2,LocalDate.of(2025,8,1),LocalDate.of(2025,8,3));
        if (res.isEmpty()){
            System.out.println("Liste vide");
        }
        else {
            for (HotelDispoDTO hotel : res) {
                System.out.println(hotel.hotel() + " " + hotel.dispo());
            }
        }
    }
}
