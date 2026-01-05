package HadrienClement.hotel_server.metier;

import java.time.LocalDate;

public class Reservation {
    private LocalDate dateD;
    private LocalDate dateF;
    private String Client;

    //Accesseurs

    public LocalDate getDateD() {
        return dateD;
    }

    public void setDateD(LocalDate dateD) {
        this.dateD = dateD;
    }

    public LocalDate getDateF() {
        return dateF;
    }

    public void setDateF(LocalDate dateF) {
        this.dateF = dateF;
    }

    public String getClient() {
        return Client;
    }

    public void setClient(String client) {
        Client = client;
    }

    public Reservation(LocalDate dateD, LocalDate dateF, String client) {
        this.dateD = dateD;
        this.dateF = dateF;
        Client = client;
    }
}
