// Note: Do not change the class name, method name, or method parameters.
// Complete the method body and write the main method logic.
import java.util.Scanner;
class SalaryCalculator{

    //Create the methods here and wirte the logic inside it  
    public int  calculateBonusSalary(int salary,int bonus){
        return salary+(salary*bonus/100);
    }
    public int  calculateDeductionSalary(int salary,int deduction){
        return salary-(salary*deduction/100);
    }
    

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int salary=sc.nextInt();
            int bonus=sc.nextInt();
                int deduction=sc.nextInt();
             
                SalaryCalculator salarycal=new SalaryCalculator();
              if(deduction > 0 && salary > 0 && bonus > 0){
                System.out.println("Salary after bonus: "+salarycal.calculateBonusSalary(salary,bonus));
            
                 System.out.println("Salary after deduction: "+salarycal.calculateDeductionSalary(salary,deduction));
              }else{
                  System.out.println("Error: Values must be greater than zero.");
              }
               
    }
}
