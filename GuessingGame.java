import java.util.Scanner;

public class Guessinggame {
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);

        int myNumber=(int) (Math.random()*100);
        int userNumber = 0;
        int attempts=0;

        do {
            System.out.println("Guess my number(1-100):");
            userNumber=sc.nextInt();
            attempts++; 
            if (userNumber==myNumber) {
                System.out.println("You guessed it right");
                System.out.println("Number of attempts: " + attempts);
                if (attempts==1) {
                    System.out.println("You are a genius");
                }
                else if (attempts<=5) {
                    System.out.println("You are good at guessing");
                }
                else if (attempts<=10) {
                    System.out.println("You are average at guessing");
                }
                else{
                    System.out.println("You need to practice more");
                }
                break;
            
            }

                else if (userNumber>myNumber) {
                    System.out.println("Your guess is too large");
                }
                else{
                    System.out.println("Your guess is too small"); 

                }
        } while (userNumber >= 0);
         System.out.println("The number was: "+myNumber);
         sc.close();
         
        
    }





}
