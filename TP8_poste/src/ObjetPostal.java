public abstract class ObjetPostal {

    //Attributs

    private String origine;
    private String destination;
    private String code_postal;
    private double poids; //en g
    private double volume; //en m3
    private int taux_recommandation;

    //Accesseurs


    public String getOrigine() {
        return origine;
    }

    private void setOrigine(String origine) {
        this.origine = origine;
    }
    public String getDestination() {
        return destination;
    }
    private void setDestination(String destination) {
        this.destination = destination;
    }
    public String getCode_postal() {
        return code_postal;
    }
    private void setCode_postal(String code_postal) {
        this.code_postal = code_postal;
    }
    public double getPoids() {
        return poids;
    }
    private void setPoids(double poids) {
        this.poids = poids;
    }
    public double getVolume() {
        return volume;
    }
    private void setVolume(double volume) {
        this.volume = volume;
    }
    public int getTaux_recommandation() {
        return taux_recommandation;
    }
    private void setTaux_recommandation(int taux) {
        if ((taux>=0)&&(taux<=2)){
            this.taux_recommandation = taux;
        }
        else{
            System.out.println("Taux différent de 0,1,2. Taux non assigné");
        }

    }

    //Constructeurs
    public ObjetPostal(){};

    public ObjetPostal(String orig,String dest, String code_postal,double pds, double vol, int taux){
        setOrigine(orig);
        setDestination(dest);
        setCode_postal(code_postal);
        setPoids(pds);
        setVolume(vol);
        setTaux_recommandation(taux);
    }

    //Methodes
    public String toString() {
        return "Objet postal de "+getOrigine()+ " va à "+ getDestination() +" "+ getCode_postal() + " de dimensions " + getPoids() +" g, "+ getVolume() + " et de recommandation " + getTaux_recommandation();
    }

    public double tarifAffranchissement() {
        double tarif=tarifBase();
        if (getTaux_recommandation()==1){
            tarif+=0.5;
        }
        else if (getTaux_recommandation()==2){
            tarif+=1.5;
        }
        return tarif;
    }
    public double tarifRemboursement() {
        if (getTaux_recommandation() == 0){
            return 0;
        }
        return 0;
    }
    abstract public double tarifBase();
}
