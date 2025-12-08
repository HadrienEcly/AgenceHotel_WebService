package TPsoap_hadrienclement;


import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import javax.xml.datatype.XMLGregorianCalendar;


@WebService
public interface ServiceWebHotel {
    @WebMethod
    boolean rechercherDispo(int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF);
    @WebMethod
    boolean reserver(int nbrLits, XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client);
}
