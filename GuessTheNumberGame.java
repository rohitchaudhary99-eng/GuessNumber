
// import java.lang.classfile.Signature;
import java.util.Random;
import java.util.Scanner;

// package BackendProject;

public class GuessTheNumberGame {
    public static void main(String[] args) {
        System.out.println("=== Welcome To Guess The Number ===");
        char choice;

        do{
            Random r = new Random();
            int computerNo = r.nextInt(101)+1;
            System.out.println("I have choosen a number between 1 to 100");
            Scanner sc = new Scanner(System.in);
            int attempts = 0;
        
            while (true) { 
                attempts++;
                
                System.out.print("Enter Your Guess :- ");
                int userNo = sc.nextInt();

                if(userNo < computerNo){
                    System.out.println("Too Low!  Try Again");
                }else if(userNo > computerNo){
                    System.out.println("Too High!  Try Again");
                }else{
                    System.out.println("Correct! You guessed the number");  
                    System.out.println("Total Attempts:- "+attempts);
                    break;
                    // return;    
                }
            }
            System.out.print("Play Again! (yes/no): ");
            choice = sc.next().charAt(0);

        }while(choice == 'y' || choice == 'Y');
        System.out.println("Loop Exited! ");
        
    }
}
