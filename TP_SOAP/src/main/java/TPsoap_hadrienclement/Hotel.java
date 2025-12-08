package TPsoap_hadrienclement;

import jakarta.jws.WebService;
import javax.xml.datatype.XMLGregorianCalendar;
import java.util.ArrayList;

@WebService(endpointInterface="TPsoap_hadrienclement.ServiceWebHotel")
public class Hotel implements ServiceWebHotel{

    // Attributs
    private String nom;
    private Ville localisation;
    private ArrayList<Chambre> chambres;


    // Accesseurs

    public String getNom() {
        return nom;
    }

    private void setNom(String nom) {
        this.nom = nom;
    }

    public Ville getLocalisation() {
        return localisation;
    }

    private void setLocalisation(Ville localisation) {
        this.localisation = localisation;
    }

    public ArrayList<Chambre> getChambres() {
        return new ArrayList<Chambre>(chambres);
    }

    public void addChambre(Chambre chambre){
        chambres.add(chambre);
    }

    //Constructeur
    public Hotel(String nom, Ville localisation, ArrayList<Chambre> chambres) {
        this.nom = nom;
        this.localisation = localisation;
        this.chambres = chambres;
    }

    //Methodes
    @Override
    public boolean rechercherDispo(int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF) {
        boolean dispo = false;
        int i = 0;
        while (!dispo && i < chambres.size()) {
            if (chambres.get(i).isAvailable(dateD,dateF)&& nbrLits <= chambres.get(i).getNbrLit()) {
                dispo = true;
                System.out.println("Chambre  "+this.getNom()+" avec disponibilité trouvée");
            }
            i+=1;
        }
        return dispo;
    }

    @Override
    public boolean reserver(int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client){
        boolean success = false;
        int i = 0;
        while (!success && i < chambres.size()) {
            if (chambres.get(i).isAvailable(dateD,dateF) && nbrLits <= chambres.get(i).getNbrLit()) {
                success = true;
                System.out.println("Chambre du "+this.getNom()+" reservée pour "+client);
                chambres.get(i).addReservation(dateD,dateF,client);
            }
            i+=1;
        }
        return success;
    };

    public String toString(){
        return getNom();
    }

}
