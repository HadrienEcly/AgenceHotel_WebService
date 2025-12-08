package TPsoap_hadrienclement;

import javax.xml.datatype.XMLGregorianCalendar;

public class Reservation {
    private XMLGregorianCalendar dateD;
    private XMLGregorianCalendar dateF;
    private String Client;

    //Accesseurs

    public XMLGregorianCalendar getDateD() {
        return dateD;
    }

    public void setDateD(XMLGregorianCalendar dateD) {
        this.dateD = dateD;
    }

    public XMLGregorianCalendar getDateF() {
        return dateF;
    }

    public void setDateF(XMLGregorianCalendar dateF) {
        this.dateF = dateF;
    }

    public String getClient() {
        return Client;
    }

    public void setClient(String client) {
        Client = client;
    }

    public Reservation(XMLGregorianCalendar dateD, XMLGregorianCalendar dateF, String client) {
        this.dateD = dateD;
        this.dateF = dateF;
        Client = client;
    }
}
