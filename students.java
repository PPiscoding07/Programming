
/**
 * Write a description of class students here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class students
{
 String college_name;
 String college_ID;
 String name;
 
 void study(){
     System.out.println("Students are Studying");
 }
 void write(){
     System.out.println("Students are Writing");
 }
 void talk(){
     System.out.println("Students are Talking");
 }
 public static void main(String[]args){
     students s=new students();
     
     s.study();
     s.write();
 }
 }
