package bruteForce;

// import scanner from util package 
import java.util.Scanner;

public class SlowBrute {
    // instantize scanner object 
     protected Scanner scanner = new Scanner(System.in);

    // instance fields
    private Long userID;

    // prompt employee id input 
    public void promptIdInput() {
        while  (true) {
            try {
                System.out.println("Enter employee ID.");
                userID = scanner.nextLong();
                scanner.nextLine();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Input a valid ID numbers only");
                scanner.nextLine();
            }
        }
    }
    // slow bute force method just icrements by 1 and tired that as a "guess"
    public void slowBrute() {
         long guess = 0; 
         long iteration = 0;
        System.out.println("Cracking ID");

        while (guess < userID ) {
              guess +=1;
              System.out.println(guess);
              iteration++;
        }

        if (guess == userID ) System.out.println("User ID: " + guess + "\n" + "Iterations: " + iteration);
    }

    // return private userId instance field value
    public Long getUserId() {
        return this.userID;
    }
}