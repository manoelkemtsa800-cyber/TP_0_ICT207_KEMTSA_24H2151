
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
}