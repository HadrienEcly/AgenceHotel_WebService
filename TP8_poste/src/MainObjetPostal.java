import java.io.Console;
import java.util.ArrayList;
import java.util.Arrays;


public class MainObjetPostal {
    public static void main(String args[]) {

        System.out.println("--- TEST OBJET POSTAL ---");

//        Objet postal est devenue une classe abstraite elle ne peux donc plus être instancié
//        ObjetPostal obj1 = new ObjetPostal("Montpellier", "Kevin à Paris", "34000", 50, 0.2, 0);
//        ObjetPostal obj2 = new ObjetPostal("Nantes", "Henry banlieu de Paris", "27840", 45, 0.1, 1);
//
//        System.out.println(obj1);
//        System.out.println("Tarif = "+obj1.tarifAffranchissement());
//        System.out.println(obj2);
//        System.out.println("Tarif = "+obj2.tarifAffranchissement());


        System.out.println("--- TEST SOUS CLASSE LETTRE ---");

        Lettre lettre1 = new Lettre("Nîmes", "La famille Kouk, igloo 2, banquise nord", "00202", 75, 0.01, 1, false);
        Lettre lettre2 = new Lettre("Nîmes", "Le chaman Sbouk, igloo 8, banquise nord", "00202", 75, 0.03, 2, true);

        System.out.println(lettre1);
        System.out.println("Tarif = "+lettre1.tarifAffranchissement());
        System.out.println(lettre2);
        System.out.println("Tarif = "+lettre2.tarifAffranchissement());

        System.out.println("--- TEST SOUS CLASSE COLIS ---");

        Colis colis1 = new Colis("Rouen", "La famille Miko, igloo 2, banquise ouest", "00202", 556, 0.1, 2, "Colis de fleur", 5);
        Colis colis2 = new Colis("Rouen", "Sculpteur Frodok, hangar 200, terres ouest", "13001", 902, 0.2, 1, "Colis de pinceaux", 8);

        System.out.println(colis1);
        System.out.println("Tarif = "+colis1.tarifAffranchissement());
        System.out.println(colis2);
        System.out.println("Tarif = "+colis2.tarifAffranchissement());

        System.out.println("--- TEST TARIF REMBOURSEMENT ---");

        System.out.println("Tarif de remboursement du colis1 = "+ colis1.tarifRemboursement());
        System.out.println("Tarif de remboursement du colis2 = "+ colis2.tarifRemboursement());
        System.out.println("Tarif de remboursement du lettre1 = "+ lettre1.tarifRemboursement());
        System.out.println("Tarif de remboursement du lettre2 = "+ lettre2.tarifRemboursement());

        System.out.println("--- TEST SAC OBJET ---");


        SacPostal sac1 = new SacPostal(new ArrayList<ObjetPostal>(Arrays.asList(colis2, lettre1, lettre2, colis1)));
        System.out.println("Volume occupé : "+ sac1.volumeOccupe());
        System.out.println("Capacité max : "+ sac1.getCapaciteMax());
        System.out.println("Valeur de remboursment : "+ sac1.valeurRemboursement());

        System.out.println("Test codepostal");
        SacPostal sac_00202 = sac1.extraireObjCodep("00202");

        for (ObjetPostal obj : sac_00202.getContenuPostal()){
            System.out.println("Objet code postal = "+ obj.getCode_postal());
        }


    }
}
