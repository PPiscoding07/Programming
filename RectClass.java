
/**
 * Write a description of class RectClass here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RectClass
{
    public static void main(String[]args){
        //behaviours
        
        Rect R1= new Rect();
        Rect R2= new Rect();
        
        //R1 object
        R1.length=10;
        R1.breadth=5;
        R1.area=R1.length*R1.breadth;
        
        //R2 object
        R2.length=9;
        R2.breadth=6;
        R2.area=R2.length*R2.breadth;
        
        //printing
        System.out.println("Details of 1st rectangle");
        System.out.println("Length = " +R1.length);
        System.out.println("Breadth = " +R1.breadth);
        System.out.println("Area = " +R1.area);
        System.out.println("");
        
        System.out.println("Details of 2nd rectangle");
        System.out.println("Length = " +R2.length);
        System.out.println("Breadth = " +R2.breadth);
        System.out.println("Area = " +R2.area);
        System.out.println("");
    
    }
}