package TPsoap_hotels_server;

import jakarta.xml.ws.Endpoint;
import java.util.ArrayList;
import java.util.Arrays;

public class HotelsPublisherServer {
    public static void main(String args[]){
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


        ArrayList<Chambre> chambres_list1 = new ArrayList<Chambre>(Arrays.asList(chambre001,chambre002,chambre003,chambre004));
        ArrayList<Chambre> chambres_list2 = new ArrayList<Chambre>(Arrays.asList(chambre008,chambre009,chambre010,chambre005));
        ArrayList<Chambre> chambres_list3 = new ArrayList<Chambre>(Arrays.asList(chambre007,chambre006,chambre011,chambre012));

        Endpoint.publish("http://localhost:8080/IbisMTP_service_web", new Hotel("Ibis Occitanie",Ville.MONTPELLIER,chambres_list1));
        System.out.println("IbisMTP up");
        Endpoint.publish("http://localhost:8080/MercureMTP_service_web", new Hotel("Mercure Comédie",Ville.MONTPELLIER,chambres_list2));
        System.out.println("MercureMTP up");
        Endpoint.publish("http://localhost:8080/HitlonPARIS_service_web", new Hotel("Hilton Chatelet",Ville.PARIS,chambres_list3));
        System.out.println("HiltonPARIS up");
        Endpoint.publish("http://localhost:8080/IbisPARIS_service_web", new Hotel("Ibis Les Halles",Ville.PARIS,chambres_list2));
        System.out.println("IbisPARIS up");




        System.out.println("Server is ready");

    }
}
