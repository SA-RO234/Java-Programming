
package simple.calculator;
import java.util.Scanner;

public class SimpleCalculator {
//    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter First Number :");
         double a =  sc.nextDouble();
         System.out.print("Enter Second Number : ");
         double b  = sc.nextDouble();
         
         System.out.print("Choose Operation (+, - , x , /  ) : ");
         char op = sc.next().charAt(0);
         
           double result = 0;
           boolean valid = true;
           
           switch(op){
               case '+' : result = a + b; break;
               case '-' : result = a - b; break;
               case '*' : result = a * b; break;
               case '/' : 
                   if(b!= 0) {
                       result = a / b;
                   }else {
                       System.out.println("Error : Devide by Zero ! ");
                       valid = false;
                   }break;
               default : 
                   System.out.print("Invlid Option ! ");
                   valid = false;
           }
            
           if(valid) System.out.println("Result : "+ result);
           
    }
    
}
