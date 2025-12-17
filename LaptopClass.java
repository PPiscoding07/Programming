
/**
 * Write a description of class LaptopClass here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LaptopClass
{
    public static void main(String[]args){
        
        //defining the objects
        Laptop L1= new Laptop();
        Laptop L2= new Laptop();
        Laptop L3= new Laptop();
        
        //giving the values
        L1.brand="Lenovo Legion";
        L1.RAM=24;
        L1.price=193000;
        
        L2.brand="Asus TUF";
        L2.RAM=8;
        L2.price=124000;
        
        L3.brand="Dell Vostro";
        L3.RAM=4;
        L3.price=80000;
        
        if(L1.RAM>8){
            System.out.println("Brand= "+L1.brand);
            System.out.println("RAM= " +L1.RAM);
            System.out.println("Price=" +L1.price);
            System.out.println("");
        }
        if(L2.RAM>8){
            System.out.println("Brand= "+L2.brand);
            System.out.println("RAM= " +L2.RAM);
            System.out.println("Price=" +L2.price);
            System.out.println("");
        }
        if(L3.RAM>8){
            System.out.println("Brand= "+L3.brand);
            System.out.println("RAM= " +L3.RAM);
            System.out.println("Price=" +L3.price);
            System.out.println("");
        }
    }
}