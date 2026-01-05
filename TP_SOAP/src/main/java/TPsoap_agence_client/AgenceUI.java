<<<<<<<< HEAD:TP_SOAP/src/main/java/TPsoap_agence_client/AgenceUI.java
package TPsoap_agence_client;

import client.agence.HotelInfo;
import client.agence.ServiceWebAgence;
import client.agence.Ville;
========
package TPrest_hadrienclement;

import HadrienClement.hotel_server.metier.Hotel;
import HadrienClement.hotel_server.metier.Ville;
>>>>>>>> REST:TP_REST/agence_server/src/main/java/TPrest_hadrienclement/AgenceUI.java

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
<<<<<<<< HEAD:TP_SOAP/src/main/java/TPsoap_agence_client/AgenceUI.java
import java.util.*;
import java.time.ZoneId;
========
import java.util.HashMap;
>>>>>>>> REST:TP_REST/agence_server/src/main/java/TPrest_hadrienclement/AgenceUI.java
import java.util.List;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;

public class AgenceUI {

    private JFrame frame;
    private final JTextField villeDField = new JTextField(8);
    private final JTextField dateDField = new JTextField(8);
    private final JTextField dateFField = new JTextField(8);
    private final JTextField nbrLitsField = new JTextField(3);
    private final JButton searchBtn = new JButton("Rechercher");
    private final JButton reserveBtn = new JButton("Réserver");
    private final DefaultListModel<client.agence.HotelInfo> listModel = new DefaultListModel<>();
    private final JList<client.agence.HotelInfo> hotelList = new JList<>(listModel);
    private final JLabel statusLabel = new JLabel("Entrez les dates (DD-MM-YYYY).");
    private final JLabel agenceNameLabel = new JLabel("");

    // Format pour les dates
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private ServiceWebAgence agence;

    public AgenceUI(ServiceWebAgence agence) {
        this.agence = agence;
        agenceNameLabel.setText(agence.getNom());
        frame = new JFrame("Réservation d'hôtel de l'agence " + agence.getNom());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 300);
        frame.setLayout(new BorderLayout(5, 5));
        frame.setLocationRelativeTo(null);

        // panneau haut
        JPanel top = new JPanel();
        top.add(new JLabel("Ville:"));
        top.add(villeDField);
        top.add(new JLabel("Début:"));
        top.add(dateDField);
        top.add(new JLabel("Fin:"));
        top.add(dateFField);
        top.add(new JLabel("Nombre de lits:"));
        top.add(nbrLitsField);
        top.add(searchBtn);

        // panneau milieu (liste)
        JScrollPane scroll = new JScrollPane(hotelList);
        hotelList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // panneau bas
        JPanel bottom = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(reserveBtn);
        reserveBtn.setEnabled(false);
        bottom.add(buttonPanel, BorderLayout.NORTH);
        bottom.add(statusLabel, BorderLayout.SOUTH);

        frame.add(top, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        // actions
        searchBtn.addActionListener(e -> rechercher());
        reserveBtn.addActionListener(e -> reserver());
        hotelList.addListSelectionListener(e -> reserveBtn.setEnabled(!hotelList.isSelectionEmpty()));
    }

    // Utilitaire : conversion LocalDate -> XMLGregorianCalendar
    private XMLGregorianCalendar toXMLGregorianCalendar(LocalDate date) {
        try {
            GregorianCalendar gc = GregorianCalendar.from(date.atStartOfDay(ZoneId.systemDefault()));
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gc);
        } catch (DatatypeConfigurationException e) {
            throw new RuntimeException(e);
        }
    }

    // Conversion texte (DD-MM-YYYY) -> XMLGregorianCalendar
    private XMLGregorianCalendar parseDateField(JTextField field) throws Exception {
        LocalDate date = LocalDate.parse(field.getText().trim(), formatter);
        return toXMLGregorianCalendar(date);
    }

    private void rechercher() {
        listModel.clear();

        if (this.checkDate(dateDField, dateFField) && this.checkNbrLits(nbrLitsField)) {
            int nbrLits = Integer.parseInt(nbrLitsField.getText().trim());
            String villeStr = villeDField.getText().trim();
            Ville ville = fromStringToVille(villeStr);

            try {
                XMLGregorianCalendar dateD = parseDateField(dateDField);
                XMLGregorianCalendar dateF = parseDateField(dateFField);

                List<HotelInfo> recherches = agence.rechercherDispoAgence(ville, nbrLits, dateD, dateF);

                for (HotelInfo hotel : recherches) {
                    if (hotel.isDisponible()) listModel.addElement(hotel);
                }

                if (listModel.isEmpty()) {
                    statusLabel.setText("Aucun hôtel disponible.");
                } else {
                    statusLabel.setText("Sélectionnez un hôtel !");
                }

            } catch (Exception e) {
                statusLabel.setText("Erreur dans les dates.");
            }
        } else {
            System.out.println("Recherche impossible.");
        }
    }

    private void reserver() {
        try {
            if (this.checkDate(dateDField, dateFField) && this.checkNbrLits(nbrLitsField)) {
                int nbrLits = Integer.parseInt(nbrLitsField.getText().trim());
                XMLGregorianCalendar dateD = parseDateField(dateDField);
                XMLGregorianCalendar dateF = parseDateField(dateFField);
                HotelInfo selectedHotel = hotelList.getSelectedValue();

                if (selectedHotel != null) {
                    agence.reserverAgence(selectedHotel, nbrLits, dateD, dateF, "Hadrien");
                    statusLabel.setText("Réservé à " + selectedHotel.getNom());
                }
                rechercher();
            }
        } catch (Exception e) {
            statusLabel.setText("Erreur lors de la réservation.");
        }
    }

    public void afficher() {
        frame.setVisible(true);
    }

    private boolean checkDate(JTextField dateDField, JTextField dateFField) {
        try {
            LocalDate dateD = LocalDate.parse(dateDField.getText().trim(), formatter);
            LocalDate dateF = LocalDate.parse(dateFField.getText().trim(), formatter);
            if (dateD.isAfter(dateF)) {
                throw new Exception("Date de début postérieure à la date de fin");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Exception en parsant la date :" + e);
            statusLabel.setText("Date invalide.");
            return false;
        }
    }

    private boolean checkNbrLits(JTextField litfield) {
        try {
            int nbrLits = Integer.parseInt(litfield.getText().trim());
            if (nbrLits >= 1) {
                return true;
            } else {
                statusLabel.setText("Nombre lit invalide. (> 0)");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Exception en parsant le nombre :" + e);
            statusLabel.setText("Nombre lit invalide.");
            return false;
        }
    }

    private Ville fromStringToVille(String value) {
        if (value == null) return null;

        for (Ville v : Ville.values()) {
            if (v.name().equalsIgnoreCase(value)) {
                return v;
            }
        }
        return null; // ou lancer une exception selon ton besoin
    }
}
