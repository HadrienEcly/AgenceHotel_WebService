package TPsoap_hadrienclement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import java.time.LocalDate;
import java.time.ZoneId;

public class mainHotel_test {

    // Méthode utilitaire pour convertir LocalDate en XMLGregorianCalendar
    private static XMLGregorianCalendar toXMLGregorianCalendar(LocalDate date) {
        try {
            GregorianCalendar gc = GregorianCalendar.from(date.atStartOfDay(ZoneId.systemDefault()));
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gc);
        } catch (DatatypeConfigurationException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String args[]) throws DatatypeConfigurationException {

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

        ArrayList<Chambre> chambres_list1 = new ArrayList<>(Arrays.asList(chambre001,chambre002,chambre003,chambre004));
        ArrayList<Chambre> chambres_list2 = new ArrayList<>(Arrays.asList(chambre008,chambre009,chambre010,chambre005));
        ArrayList<Chambre> chambres_list3 = new ArrayList<>(Arrays.asList(chambre007,chambre006,chambre011,chambre012));

        Hotel Hilton = new Hotel("Hilton", Ville.MONTPELLIER, chambres_list1);
        Hotel Ibis = new Hotel("Ibis", Ville.MONTPELLIER, chambres_list2);
        Hotel Mercure = new Hotel("Mercure", Ville.PARIS, chambres_list3);

        // Réservations avec XMLGregorianCalendar
        System.out.println("Reservation 1 = " + Mercure.reserver(4,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 12)),
                "Jerome"));

        System.out.println("Reservation 2 = " + Ibis.reserver(5,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 1)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 3)),
                "Christophe"));

        System.out.println("Reservation 3 = " + Hilton.reserver(2,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 13)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 14)),
                "Ethan"));

        // Recherches de disponibilité
        System.out.println("Recherche 1 = " + Mercure.rechercherDispo(4,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 1)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 10))));

        System.out.println("Recherche 2 = " + Ibis.rechercherDispo(5,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 12))));

        System.out.println("Recherche 3 = " + Hilton.rechercherDispo(2,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 12)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 16))));

        System.out.println("Recherche 4 = " + Mercure.rechercherDispo(1,
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 10, 22))));

        ///  TEST AGENCES ///
        System.out.println("----- TEST AGENCE -----");
        ArrayList<Hotel> hotels = new ArrayList<>(Arrays.asList(Hilton,Ibis,Mercure));
        Agence agence1 = new Agence("Agence1",hotels);

        System.out.println("Check 1 = " + agence1.rechercherDispo(Ville.MONTPELLIER,2,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 12))));

        System.out.println("Check 2 = " + agence1.rechercherDispo(Ville.PARIS,2,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 12))));

        System.out.println("Check 3 = " + agence1.rechercherDispo(Ville.MONTPELLIER,4,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 12))));

        System.out.println("Check 4 = " + agence1.rechercherDispo(Ville.MARSEILLE,2,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 12))));

        System.out.println("Reservation 1 = " + agence1.reserver(Hilton,2,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 11)),
                "Ethan"));

        System.out.println("Reservation 2 = " + agence1.reserver(Mercure,2,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 14)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 18)),
                "Ilan"));

        System.out.println("Reservation 3 = " + agence1.reserver(Ibis,5,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 14)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 18)),
                "Manon"));

        System.out.println("Reservation 4 = " + agence1.reserver(Hilton,2,
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 10)),
                toXMLGregorianCalendar(LocalDate.of(2025, 8, 12)),
                "Thierry"));
    }
}
