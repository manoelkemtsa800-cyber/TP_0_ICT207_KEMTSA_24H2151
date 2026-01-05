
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
}