
/**
 * Write a description of class SquareClass here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class SquareClass
{
   public static void main(String[]args){
       Scanner sc=new Scanner(System.in);
       
       Sqaure S1= new Sqaure();
       Sqaure S2= new Sqaure();
       
       System.out.println("Enter the length for 1st Square");
       S1.length= sc.nextInt();
       S1.area= S1.length*S1.length;
       
       System.out.println("Enter the length for 2nd Square");
       S2.length=sc.nextInt();
       S2.area= S2.length*S2.length;
       
       System.out.println("The area of 1st Square is " +S1.area);
       System.out.println("");
       System.out.println("The area of 2nd Square is " +S2.area);
       
   }
}