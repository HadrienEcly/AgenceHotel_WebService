package TPsoap_agence_server;

import client.hotels.Ville;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

import javax.xml.datatype.XMLGregorianCalendar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@WebService
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT)
public interface ServiceWebAgence {

    @WebMethod
    @WebResult(name = "listeHotels") // <-- On impose ce nom dans le XML
    List<HotelInfo> rechercherDispoAgence(
            @WebParam(name = "ville") Ville ville,
            @WebParam(name = "nbrLits") int nbrLits,
            @WebParam(name = "dateD") XMLGregorianCalendar dateD,
            @WebParam(name = "dateF") XMLGregorianCalendar dateF
    );
    @WebMethod
    boolean reserverAgence(HotelInfo hotel, int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client);
    @WebMethod
    String getNom();

}


