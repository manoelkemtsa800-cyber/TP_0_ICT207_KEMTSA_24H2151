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