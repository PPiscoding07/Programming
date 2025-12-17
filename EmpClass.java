
/**
 * Write a description of class EmpClass here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class EmpClass
{
   public static void main(String[]args){
       
       //creating emp objects
       
       Emp E1 =new Emp();
       Emp E2 =new Emp();
       Emp E3 =new Emp();
       
       //giving the values
       
       E1.id=01;
       E1.name="Pratish J. Adhakari";
       E1.salary=50000;
       
       E2.id=02;
       E2.name="Prasham Shrestha";
       E2.salary=49000;
       
       E3.id=03;
       E3.name="Pratyush GC";
       E3.salary=45000;
       
       System.out.println("Employee 01");
       System.out.println("Emp ID= "+E1.id);
       System.out.println("Name= " +E1.name);
       System.out.println("Salary= " +E1.salary);
       System.out.println("");
       
       System.out.println("Employee 02");
       System.out.println("Emp ID= "+E2.id);
       System.out.println("Name= " +E2.name);
       System.out.println("Salary= " +E2.salary);
       System.out.println("");
       
       System.out.println("Employee 03");
       System.out.println("Emp ID= "+E3.id);
       System.out.println("Name= " +E3.name);
       System.out.println("Salary= " +E3.salary);
       System.out.println("");
       
       if(E1.salary>E2.salary && E1.salary>E3.salary){
           System.out.println("Employee with highest salary");
           System.out.println("Employee 01 has the highest salary and his details are");
           System.out.println("Emp ID= "+E1.id);
           System.out.println("Name= " +E1.name);
           System.out.println("Salary= " +E1.salary);
           System.out.println("");
       }
       else if(E2.salary>E1.salary && E2.salary>E3.salary){
           System.out.println("Employee with highest salary");
           System.out.println("Employee 02 has the highest salary and his details are");
           System.out.println("Emp ID= "+E2.id);
           System.out.println("Name= " +E2.name);
           System.out.println("Salary= " +E2.salary);
           System.out.println("");
       }
       else{
           System.out.println("Employee with highest salary");
           System.out.println("Employee 03 has the highest salary and his details are");
           System.out.println("Emp ID= "+E3.id);
           System.out.println("Name= " +E3.name);
           System.out.println("Salary= " +E3.salary);
           System.out.println("");
       }
   }
}