package HadrienClement.TPrest_client.UI;

import HadrienClement.TPrest_client.client.AgenceClient;
import HadrienClement.TPrest_client.dto.HotelDTO;
import HadrienClement.TPrest_client.dto.HotelDispoDTO;
import HadrienClement.TPrest_client.metier.Ville;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenceUI {

    private JFrame frame;
    private final JTextField villeDField = new JTextField(8);
    private final JTextField dateDField = new JTextField(8);
    private final JTextField dateFField = new JTextField(8);
    private final JTextField nbrLitsField = new JTextField(3);
    private final JButton searchBtn = new JButton("Rechercher");
    private final JButton reserveBtn = new JButton("Réserver");
    private final DefaultListModel<HotelDTO> listModel = new DefaultListModel<>();
    private final JList<HotelDTO> hotelList = new JList<>(listModel);
    private final JLabel statusLabel = new JLabel("Entrez les dates (DD-MM-YYYY).");
    private final JLabel agenceNameLabel = new JLabel("");

    private String client ="Hadrien";
    // Format pour les dates
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private AgenceClient agenceClient;

    public AgenceUI(AgenceClient agenceClient) {
        this.agenceClient = agenceClient;
        agenceNameLabel.setText(agenceClient.getNom());
        frame = new JFrame("Réservation d'hôtel de l'agence "+agenceClient.getNom());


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

    private void rechercher() {
        listModel.clear();

        if (this.checkDate(dateDField,dateFField)&&this.checkNbrLits(nbrLitsField)) {
            int nbrLits = Integer.parseInt(nbrLitsField.getText().trim());
            LocalDate dateF = LocalDate.parse(dateFField.getText().trim(), formatter);
            LocalDate dateD = LocalDate.parse(dateDField.getText().trim(), formatter);
            String villeStr = villeDField.getText().trim();
            Ville ville = fromStringToVille(villeStr);

            ArrayList<HotelDispoDTO> dispoList = (ArrayList<HotelDispoDTO>) agenceClient.checkDisponibilite(ville, nbrLits, dateD, dateF);

            for (HotelDispoDTO hotelDispo : dispoList) {
                HotelDTO hotelName = hotelDispo.hotel();
                boolean isAvailable = hotelDispo.dispo();

                if (isAvailable) {
                    listModel.addElement(hotelName);
                }
            }

            if (listModel.isEmpty()) {
                statusLabel.setText("Aucun hôtel disponible.");
            } else {
                statusLabel.setText("Sélectionnez un hôtel !");
            }
        }
        else{
            System.out.println("Recherche impossible.");
        }
    }

    private void reserver() {
        try {

            if (this.checkDate(dateDField,dateFField)&&this.checkNbrLits(nbrLitsField)) {
                int nbrLits = Integer.parseInt(nbrLitsField.getText().trim());
                LocalDate dateD = LocalDate.parse(dateDField.getText().trim(), formatter);
                LocalDate dateF = LocalDate.parse(dateFField.getText().trim(), formatter);
                HotelDTO selectedHotel = hotelList.getSelectedValue();
                String clientName = this.client;

                if (selectedHotel != null) {
                    boolean done = agenceClient.reserve(selectedHotel,nbrLits,dateD,dateF,clientName);
                    if (done) {
                        statusLabel.setText("Réservé à " + selectedHotel.nom());
                    }
                    else
                    {
                        statusLabel.setText("Erreur lors de la réservation à " + selectedHotel.nom());
                    }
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

    private boolean checkDate(JTextField dateDField,JTextField dateFField){
        try {
            LocalDate dateD=LocalDate.parse(dateDField.getText().trim(), formatter);
            LocalDate dateF=LocalDate.parse(dateFField.getText().trim(), formatter);
            if (dateD.isAfter(dateF)){
                throw new Exception("Date de debut postérieure à la date de fin");
            }
            return true;
        }
        catch(Exception e){
            System.out.println("Exception en parsant la date :" +e);
            statusLabel.setText("Date invalide.");
            return false;
        }
    }

    private boolean checkNbrLits(JTextField litfield){
        try{
            int nbrLits = Integer.parseInt(litfield.getText().trim());

            if(nbrLits>=1){
                return true;
            }
            else{
                statusLabel.setText("Nombre lit invalide. (> 0)");
                return false;}
        }
        catch(Exception e){
            System.out.println("Exception en parsant la date :" +e);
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
