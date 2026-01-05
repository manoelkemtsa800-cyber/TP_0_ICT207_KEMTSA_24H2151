
class Voiture {
    
    private String nom;
    private int puissance;
    private boolean estDemarre;
    private double vitesse;

    public Voiture(String nom, int puissance, boolean estDemarre, double vitesse) {
        this.nom = nom;
        this.puissance = puissance;
        this.estDemarre = estDemarre;
        this.vitesse = vitesse;
    }

    public void demarre() {
        estDemarre = true;
    }

    public int deQuellePuissance() {
        return puissance;
    }

    public void afficher() {
        System.out.println("Nom : " + nom);
        System.out.println("Puissance : " + puissance);
        System.out.println("Est démarrée : " + estDemarre);
        System.out.println("Vitesse : " + vitesse);
    }
}

class VoitureElectrique extends Voiture {
   
    private String typeChargeur;

    public VoitureElectrique(String nom, int puissance, boolean estDemarre, double vitesse, String typeChargeur) {
        super(nom, puissance, estDemarre, vitesse);
        this.typeChargeur = typeChargeur;
    }

    public void afficher() {
        super.afficher();  
        System.out.println("Type : Electrique");
        System.out.println("Chargeur : " + typeChargeur);
    }
}

public class TestVoiture {
    public static void main(String[] args) {
        VoitureElectrique maVoitureElectrique = new VoitureElectrique("VoitureElect", 5, false, 1, "Chargeur20");
        maVoitureElectrique.afficher();
    }
}