public class Colis extends ObjetPostal {
    private String declaration_contenu;
    private double valeur_declare;

    //Accesseurs

    public String getDeclaration_contenu() {
        return declaration_contenu;
    }

    public void setDeclaration_contenu(String declaration_contenu) {
        this.declaration_contenu = declaration_contenu;
    }

    public double getValeur_declare() {
        return valeur_declare;
    }

    public void setValeur_declare(double valeur_declare) {
        this.valeur_declare = valeur_declare;
    }

    //Constructeur

    public Colis(String orig, String dest, String code_postal, double pds, double vol, int taux, String declaration_contenu, double valeur_declare) {
        super(orig, dest, code_postal, pds, vol, taux);
        setDeclaration_contenu(declaration_contenu);
        setValeur_declare(valeur_declare);
    }

    //Methodes


    @Override
    public String toString() {
        return super.toString() + " " + getDeclaration_contenu() + " " + getValeur_declare();
    }
    @Override
    public double tarifAffranchissement() {
        double tarif_colis = 0;
        if (getVolume() > 0.125) {
            tarif_colis += 3;
        }
        return super.tarifAffranchissement() + tarif_colis;
    }
    @Override
    public double tarifRemboursement() {
        double tarif_colis = super.tarifAffranchissement();
        if (getTaux_recommandation()==1) return tarif_colis + getValeur_declare()*1.1;
        else if (getTaux_recommandation()==2) return tarif_colis + getValeur_declare()*1.5;
        else return tarif_colis;
    }

    @Override
    public double tarifBase() {
            return 2;
    }
}
