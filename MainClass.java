
/**
 * Write a description of class Book here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

   public class MainClass{
   public static void main(String[]args){
       //defining the books
       Book B1 =new Book();
       Book B2 =new Book();
       Book B3 =new Book();
       
       //adding the details of 1st book
       B1.title= "Atomic Habit";
       B1.author="Pratish J. Adhakari";
       B1.price=400;
       
       //adding the details of 2nd book
       B2.title="Ikigai";
       B2.author="Anubhav Panthi";
       B2.price=300;
       
       //adding the details of 3rd book
       B3.title="The Pursuit of Happyness";
       B3.author="Prasham Sherestha";
       B3.price=200;
       
       //printing the details of the books
       System.out.println("Details of the 1st book are");
       System.out.println("Title" +B1.title);
       System.out.println("Author" +B1.author);
       System.out.println("Price" +B1.price);
       System.out.println("");
       
       System.out.println("Details of the 2nd book are");
       System.out.println("Title" +B2.title);
       System.out.println("Author" +B2.author);
       System.out.println("Price" +B2.price);
       System.out.println("");

       System.out.println("Details of the 3rd book are");
       System.out.println("Title" +B3.title);
       System.out.println("Author" +B3.author);
       System.out.println("Price" +B3.price);
       System.out.println("");

   }
}
