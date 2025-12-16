package TPsoap_agence_client;

import client.agence.ServiceWebAgence;
import jakarta.xml.ws.Service;

import javax.swing.*;
import java.net.URI;
import java.net.URL;
import java.time.LocalDate;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.namespace.QName;
import java.time.ZoneId;

public class ClientAgence {

    public static void main(String args[]) throws Exception {

        ServiceWebAgence Booking = createPort("http://localhost:8090/booking_agence_service_web?wsdl");
        // Interface graphique
        SwingUtilities.invokeLater(() -> {
            AgenceUI ui = new AgenceUI(Booking);
            ui.afficher();
        });
    }

    // Méthode utilitaire pour convertir LocalDate en XMLGregorianCalendar
    private static XMLGregorianCalendar toXMLGregorianCalendar(LocalDate date) {
        try {
            GregorianCalendar gc = GregorianCalendar.from(date.atStartOfDay(ZoneId.systemDefault()));
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gc);
        } catch (DatatypeConfigurationException e) {
            throw new RuntimeException(e);
        }
    }

    // Méthode utilitaire pour créer un port
    private static ServiceWebAgence createPort(String wsdlUrl) throws Exception {
        URL url = new URI(wsdlUrl).toURL();
        QName SERVICE_NAME = new QName("http://TPsoap_agence_server/", "AgenceService"); // vérifier targetNamespace et nom
        Service service = Service.create(url, SERVICE_NAME);
        return service.getPort(ServiceWebAgence.class);
    }
}
