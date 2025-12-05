public class Lettre extends ObjetPostal{

    //Attributs
    private boolean urgente;

    //Accesseurs
    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    //Constructeurs
    public Lettre(String ori, String dest, String code_postal, double poids, double vol, int taux, boolean urg) {
        super(ori,dest,code_postal,poids,vol,taux);
        setUrgente(urg);
    }

    //Methode

    public String toString() {
    return super.toString() + " lettre urgente : "+isUrgente();
    }
    @Override
    public double tarifAffranchissement(){
        double tarif_lettres =0;
        if (isUrgente()){
            tarif_lettres+=0.30;
        }
        return super.tarifAffranchissement() + tarif_lettres;

    }
    @Override
    public double tarifRemboursement(){
        double tarif_lettre = super.tarifAffranchissement();
        if (getTaux_recommandation()==1) return tarif_lettre + 1.5;
        else if (getTaux_recommandation()==2) return tarif_lettre + 15;
        else return tarif_lettre;
    }

    @Override
    public double tarifBase() {
        return 0;
    }
}
