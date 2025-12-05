import java.util.ArrayList;

public class SacPostal {
    private ArrayList<ObjetPostal> contenuPostal;
    private double capaciteMax;

    public ArrayList<ObjetPostal> getContenuPostal() {
        return new ArrayList<>(contenuPostal);
    }
    public void setContenuPostal(ArrayList<ObjetPostal> contenu) {
        double volume_contenu=0;
        for (ObjetPostal obj : contenu)
            volume_contenu += obj.getVolume();
        if (volume_contenu>getCapaciteMax()){
            System.out.println("Le contenu est trop volumineux, rien n'a été ajouté");
        }
        else {
            this.contenuPostal = contenu;
        }
    }

    public void addContenuPostal(ObjetPostal obj) {
        double volume_contenu=obj.getVolume();
        if (volume_contenu>getCapaciteMax()){
            System.out.println("Le contenu est trop volumineux, rien n'a été ajouté");
        }
        else {
            contenuPostal.add(obj);
        }
    }

    public double getCapaciteMax() {
        return capaciteMax;
    }

    public void setCapaciteMax(double capaciteMax) {
        this.capaciteMax = capaciteMax;
    }
// CONSTRU

    public SacPostal(){};
    public SacPostal(ArrayList<ObjetPostal> contenuPostal) {
        this.contenuPostal = new ArrayList<ObjetPostal>(contenuPostal);
        this.capaciteMax = baseCapacite();
    }
    public SacPostal(ArrayList<ObjetPostal> contenuPostal, double capaciteMax) {
        this.contenuPostal = new ArrayList<ObjetPostal>(contenuPostal);
        setCapaciteMax(capaciteMax);
    }

    //
    private double baseCapacite(){
        return 0.5;
    }

    public double volumeOccupe(){
        //5dm3 en m3
        double volumeBaseSac = 0.005;
        double volumeContenu=0;
        for (ObjetPostal obj : getContenuPostal()){
            volumeContenu += obj.getVolume();
        }
        return volumeBaseSac+volumeContenu;

    }
    public double valeurRemboursement(){
        double rembouContenu=0;
        for (ObjetPostal obj : getContenuPostal()){
            rembouContenu += obj.tarifRemboursement();
        }
        return rembouContenu;
    }

    public SacPostal extraireObjCodep(String codePos){
        ArrayList<ObjetPostal> newListObj = new ArrayList<>();
        for (ObjetPostal obj : getContenuPostal()){
            if (obj.getCode_postal().equalsIgnoreCase(codePos)){
                newListObj.add(obj);
            }
        }
        if (newListObj.size() > 0){
            return new SacPostal(newListObj,getCapaciteMax());
        }
        else{
            System.out.println("Aucun objet de même code postal trouvé");
            return new SacPostal(null,getCapaciteMax());
        }
    }
}

