
public class Voiture {
   
    private int puissance;       
    private boolean peutDemarrer; 
    private float vitesse;      
    
    public Voiture(int puissance, boolean peutDemarrer, float vitesse) {
        this.puissance = puissance;
        this.peutDemarrer = peutDemarrer;
        this.vitesse = vitesse;
    }

    public int typeDeQuellePuissance() {
        return puissance;
    }

    public void demarrer() {
        this.peutDemarrer = true;
    }

    public void accelerer(float p) {
        this.vitesse += p;
    }

    public void afficher() {
        System.out.println("Puissance : " + puissance);
        System.out.println("Peut démarrer : " + peutDemarrer);
        System.out.println("Vitesse : " + vitesse);
    }
}

class VoitureElectrique extends Voiture {
   
    private String typeChargeur; 
    public VoitureElectrique(int puissance, boolean peutDemarrer, float vitesse, String typeChargeur) {
        super(puissance, peutDemarrer, vitesse);
        this.typeChargeur = typeChargeur;
    }

    public void afficher() {
        super.afficher(); 
        System.out.println("Type : Electrique");
        System.out.println("Chargeur : " + typeChargeur);
    }
}

class VoitureCarburant extends Voiture {
   
    private String typeCarburant;
    public VoitureCarburant(int puissance, boolean peutDemarrer, float vitesse, String typeCarburant) {
        super(puissance, peutDemarrer, vitesse);
        this.typeCarburant = typeCarburant;
    }

    public void afficher() {
        super.afficher(); 
        System.out.println("Type : Carburant");
        System.out.println("Carburant : " + typeCarburant);
    }
}

class TestVoiture {
    public static void main(String[] args) {
       
        Voiture ve = new VoitureElectrique(100, false, 0.0f, "Type2");
        ve.afficher();

        System.out.println();
        Voiture vc = new VoitureCarburant(150, true, 50.0f, "Essence");
        vc.afficher(); 
        ve.demarrer();
        ve.accelerer(20.5f);
        System.out.println("\nAprès démarrage et accélération :");
        ve.afficher();
    }
}