package TPsoap_agence_server;

import java.net.URI;
import java.net.URL;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.Arrays;


 // le service (Service class)
import client.hotels.ServiceWebHotel;           // le port (interface générée)

import javax.xml.datatype.XMLGregorianCalendar;

import javax.xml.namespace.QName;
import jakarta.xml.ws.Endpoint;
import jakarta.xml.ws.Service;


public class AgencePublisherServer {

    public static void main(String[] args) throws Exception {

        // Recuperation des hotels distants
        ServiceWebHotel ibismtp_port   = createPort("http://localhost:8080/IbisMTP_service_web?wsdl");
        ServiceWebHotel mercuremtp_port = createPort("http://localhost:8080/MercureMTP_service_web?wsdl");
        ServiceWebHotel ibisparis_port    = createPort("http://localhost:8080/IbisPARIS_service_web?wsdl");

        ibisparis_port.rechercherDispo(3,toGCdate(LocalDate.of(2025,10,1)), toGCdate(LocalDate.of(2025,10,5)));
        ibismtp_port.rechercherDispo(3,toGCdate(LocalDate.of(2025,10,1)), toGCdate(LocalDate.of(2025,10,5)));
        mercuremtp_port.rechercherDispo(3,toGCdate(LocalDate.of(2025,10,1)), toGCdate(LocalDate.of(2025,10,5)));

        ArrayList<ServiceWebHotel> hotels_port_list = new ArrayList<ServiceWebHotel>(Arrays.asList(ibisparis_port,ibismtp_port,mercuremtp_port));

        //On change de port car les hotels ont le 8080
        Endpoint.publish("http://localhost:8090/booking_agence_service_web", new Agence("Booking",hotels_port_list));
        System.out.println("Agence Booking up");


    }

    //Transforme local date en un format qui passe en xml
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

