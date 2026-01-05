package HadrienClement.hotel_server.metier;

import java.time.LocalDate;
import java.util.ArrayList;

public class Chambre {

    //Attributs
    private String numero;
    private int nbrLit;
    private double prix;
    private ArrayList<Reservation> reservations;

    //Accesseurs



    public int getNbrLit() {
        return nbrLit;
    }

    public double getPrix() {
        return prix;
    }

    public String getNumero() {
        return numero;
    }

    private void setNumero(String numero) {
        this.numero = numero;
    }
    //Constructeur

    public Chambre(String numero, int nbrLit, double prix) {
        this.numero = numero;
        this.nbrLit = nbrLit;
        this.prix = prix;
        this.reservations = new ArrayList<Reservation>();
    }

    //Methodes
    public boolean isAvailable(LocalDate dateD, LocalDate dateF) {
        if (!reservations.isEmpty()){
            for (Reservation r : reservations) {
                if (!(dateF.isBefore(r.getDateD()) || dateD.isAfter(r.getDateF()))) {
                    System.out.println("Reservation de " + r.getClient()+ " aux mêmes dates trouvé, chambre indisponible");
                    return false; // indisponible
                }
            }
        }
        return true; // disponible
    }
    public void addReservation(LocalDate dateD, LocalDate dateF, String client){
        reservations.add(new Reservation(dateD,dateF,client));
    }
}
