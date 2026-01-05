NOM: kemtsa djatsa 
prenom: prince manoel
matricule : 24h2151
public class Point
{
     double x,y;
     Point (double a, double b)
     {
        int n;
        x=a;
        y=b;
     }
     Point ()
     {
        x=0;
        y=0;
     }
     void deplacer (double dx, double dy)
     {
        x=x+dx;
        y=y+dy;
     }
     public static void main(String[] args)
     {
        Point p1 = new Point();
        System.out.println("Point p1 :(" + p1.x + ", " + p1.y + ")"); 
        Point p2 = new Point(3.0, 4.0);
        System.out.println("Point p2 :(" + p2.x + ", " + p2.y + ")"); 
        p2.deplacer(1.5, -2.0);
        System.out.println("Point p2 après déplacement : (" + p2.x + ", " + p2.y + ")"); 
     }
}
(class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    Point() {
        this.x = 0;
        this.y = 0;
    }

    void afficher() {
        System.out.println("(" + this.x + ", " + this.y + ")");
    }

    double distance(Point p) {
        return Math.sqrt((this.x - p.x) * (this.x - p.x) + (this.y - p.y) * (this.y - p.y));
    }

    void deplacer(double dx, double dy) {
        this.x = this.x + dx;
        this.y = this.y + dy;
    }
}

public class TestPoint {
    public static void main(String[] args) {
        Point p1 = new Point(3,1); 
        Point p2 = new Point();     
        Point p3 = new Point(p1);   
        System.out.println("P2: "+p2.x+","+p2.y); 
        p3.afficher(); 
        System.out.println(p1.distance(p2));  
        p3.deplacer(-3, -2);  
        p3.afficher(); 
    }
})
(
class Division {
 
    double diviser_instance(double a, double b) {
        return a / b;
    }
    
    static double diviser_classe(double a, double b) {
        return a / b;
    }
}

public class TestDivision {
    public static void main(String[] args) {
        System.out.println("Résultat méthode de classe : "+Division.diviser_classe(10, 2));  
        Division d = new Division();  
        System.out.println("Résultat méthode d'instance : "+d.diviser_instance(10, 2)); 
    }
})
(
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
})
(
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
})
(
public class Animal {
   
    protected String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public void crier() {
        System.out.println("L'animal crie.");
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Animal [nom=" + nom + "]";
    }
}

class Pangolin extends Animal {
    
    private int nbEcailles;

   
    public Pangolin(String nom, int nbEcailles) {
        super(nom);
        this.nbEcailles = nbEcailles;
    }
    public int getNbEcailles() {
        return nbEcailles;
    }
    public void setNbEcailles(int nbEcailles) {
        this.nbEcailles = nbEcailles;
    }

    @Override
    public void crier() {
        System.out.println("Le pangolin gratte ses écailles !");
    }
    @Override
    public String toString() {
        return "Pangolin [nom=" + nom + ", nbEcailles=" + nbEcailles + "]";
    }
}

class Canard extends Animal {
    
    private String couleurPlumes;

    public Canard(String nom, String couleurPlumes) {
        super(nom);
        this.couleurPlumes = couleurPlumes;
    }

    public String getCouleurPlumes() {
        return couleurPlumes;
    }

    @Override
    public void crier() {
        System.out.println("Coin coin !");
    }

    @Override
    public String toString() {
        return "Canard [nom=" + nom + ", couleurPlumes=" + couleurPlumes + "]";
    }
}

class Prof extends Animal {
   
    private int nbEtudiants;

    public Prof(String nom, int nbEtudiants) {
        super(nom);
        this.nbEtudiants = nbEtudiants;
    }

    @Override
    public void crier() {
        System.out.println("Blah blah blah ! (le prof parle)");
    }

    public void endormir() {
        System.out.println("Zzz... Le prof endort ses " + nbEtudiants + " étudiants !");
    }

    @Override
    public String toString() {
        return "Prof [nom=" + nom + ", nbEtudiants=" + nbEtudiants + "]";
    }
}

class PangolinALongueQueue extends Pangolin {
   
    private int longueurQueue;

    public PangolinALongueQueue(String nom, int nbEcailles, int longueurQueue) {
        super(nom, nbEcailles);
        this.longueurQueue = longueurQueue;
    }

    public int getLongueurQueue() {
        return longueurQueue;
    }

    @Override
    public void crier() {
        System.out.println("Le pangolin à longue queue fouette l'air !");
    }

    @Override
    public String toString() {
        return "PangolinALongueQueue [nom=" + nom + ", nbEcailles=" + getNbEcailles() + ", longueurQueue=" + longueurQueue + "]";
    }
}

class TestAnimal {
    public static void main(String[] args) {
        
        Animal animal = new Animal("AnimalGénérique");
        Pangolin pangolin = new Pangolin("Pango", 1000);
        Canard canard = new Canard("Donald", "Blanc");
        Prof prof = new Prof("M. Smith", 30);
        PangolinALongueQueue pangolinQueue = new PangolinALongueQueue("PangoLong", 1500, 50);
        Animal[] animaux = {animal, pangolin, canard, prof, pangolinQueue};

        System.out.println("Cris des animaux :");
        for (Animal a : animaux) {
            a.crier();
        }

        System.out.println("\nReprésentations toString :");
        for (Animal a : animaux) {
            System.out.println(a.toString());
        }
        prof.endormir();
        canard.setNom("Daffy");
        System.out.println("\nAprès changement de nom : " + canard.toString());
    }
})
