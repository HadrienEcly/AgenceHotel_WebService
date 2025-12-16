package TPsoap_hotel_client;

import java.net.URI;
import java.net.URL;
import java.time.LocalDate;

import client.hotels.ServiceWebHotel;           // le port (interface générée)

import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;

public class ClientHotel {

    public static void main(String[] args) throws Exception {

        ServiceWebHotel ibismtp_port   = createPort("http://localhost:8080/IbisMTP_service_web?wsdl");
        ServiceWebHotel mercuremtp_port = createPort("http://localhost:8080/MercureMTP_service_web?wsdl");
        ServiceWebHotel ibisparis_port    = createPort("http://localhost:8080/IbisPARIS_service_web?wsdl");
        ServiceWebHotel hiltonparis_port = createPort("http://localhost:8080/HitlonPARIS_service_web");

        ibisparis_port.rechercherDispo(3,toGCdate(LocalDate.of(2025,10,1)), toGCdate(LocalDate.of(2025,10,5)));
        ibismtp_port.rechercherDispo(3,toGCdate(LocalDate.of(2025,10,1)), toGCdate(LocalDate.of(2025,10,5)));
        mercuremtp_port.rechercherDispo(3,toGCdate(LocalDate.of(2025,10,1)), toGCdate(LocalDate.of(2025,10,5)));
        System.out.println(""+mercuremtp_port.getLocalisation());
        System.out.println(""+mercuremtp_port.getNom());
        System.out.println(""+hiltonparis_port.getNom());
    }

    private static XMLGregorianCalendar toGCdate(LocalDate date) throws Exception {
        javax.xml.datatype.DatatypeFactory dtf = javax.xml.datatype.DatatypeFactory.newInstance();
        return dtf.newXMLGregorianCalendar(date.toString());
    }

    //Permet de créer le port pour chaque instance d'hotel
    private static ServiceWebHotel createPort(String wsdlUrl) throws Exception {
        URL url = new URI(wsdlUrl).toURL();
        QName SERVICE_NAME = new QName("http://TPsoap_hotels_server/", "HotelService"); // vérifier targetNamespace et nom
        Service service = Service.create(url, SERVICE_NAME);
        return service.getPort(ServiceWebHotel.class);
    }
}

