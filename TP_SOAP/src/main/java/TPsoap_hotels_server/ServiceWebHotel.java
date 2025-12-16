package TPsoap_hotels_server;


import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import javax.xml.datatype.XMLGregorianCalendar;


@WebService
public interface ServiceWebHotel {
    @WebMethod
    String getNom();
    @WebMethod
    Ville getLocalisation();
    @WebMethod
    boolean rechercherDispo(int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF);
    @WebMethod
    boolean reserver(int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client);
}
