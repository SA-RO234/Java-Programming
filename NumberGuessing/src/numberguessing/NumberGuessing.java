
package numberguessing;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] my) {
      
        
       Random rand = new Random();
       int target  = rand.nextInt(100) + 1;
       Scanner sc = new Scanner(System.in);
       int guess = 0 , attempts =0 ;
       
       System.out.println("Guess the number between 1 to 100 ! ");
       
          while(guess != target){
               System.out.print("Enter your guess : ");
               guess = sc.nextInt();
               attempts++;
               
               if(guess > target){
                    System.out.println("Too hight ! ");
               }else if(guess < target){
                    System.out.println("Too Low!");
               }else{
                    System.out.println("Correct ! your guess it in "+attempts+" tries.");
               }
          }
     } 
}
