
/**
 * Write a description of class students_class here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class students_class
{
    //common properties of all students
   String college_name;
   String college_Id;
   String Full_name;
   
   //common Behaviours
   
   public static void main(String[]args){
       students_class Samik = new students_class();
       students_class Gaurav = new students_class();
       students_class Prince = new students_class();
       
       //Samik object
       Samik.college_name="Islington College";
       Samik.college_Id="np01nt4a28984";
       Samik.Full_name="Samik Nepal";
       
       //gaurav object
       
       Gaurav.college_name="Islington College";
       Gaurav.college_Id="np01nt4a28904";
       Gaurav.Full_name="Gaurav Nepal";
       
       //Prince object
       
       Prince.college_name="Islington College";
       Prince.college_Id="np01nt4a28024";
       Prince.Full_name="Prince Gautam";
       
   }
}