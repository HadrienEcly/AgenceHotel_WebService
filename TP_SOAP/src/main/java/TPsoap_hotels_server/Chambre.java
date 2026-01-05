<<<<<<<< HEAD:TP_SOAP/src/main/java/TPsoap_hotels_server/Chambre.java
package TPsoap_hotels_server;
========
package HadrienClement.hotel_server.metier;
>>>>>>>> REST:TP_REST/TPrest_client/src/main/java/HadrienClement/hotel_server/metier/Chambre.java

import java.util.ArrayList;
import javax.xml.datatype.XMLGregorianCalendar;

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
    public boolean isAvailable(XMLGregorianCalendar dateD, XMLGregorianCalendar dateF) {
        if (!reservations.isEmpty()){
            for (Reservation r : reservations) {
                if (!(dateF.compare(r.getDateD()) == -1 || dateD.compare(r.getDateF()) == 1)){
                    System.out.println("Reservation de " + r.getClient()+ " aux mêmes dates trouvé, chambre indisponible");
                    return false; // indisponible
                }
            }
        }
        return true; // disponible
    }
    public void addReservation(XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client){
        reservations.add(new Reservation(dateD,dateF,client));
    }
}
