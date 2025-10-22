package bruteForce;

public class FastBrute extends SlowBrute {
    // instance fields 
    private long upperBound = 1;
    private long middleBound; 
    private long lowerBound;
    private long iterations = 0;


    // prompt the user to select type of brute force 
    public void promptBrute(){ 
        // infinite loop
        while(true) {
            System.out.println("Would you like to fast brute force The id? (Y, N)");

            // trims input of whitespace sets string to lower case
            String input = scanner.nextLine().trim().toLowerCase();
            switch(input) {
                case "y" -> {
                    System.out.println(fastBrute()); 
                    return;
                } 

                case "n" -> {
                    slowBrute();
                    return;
                } 

                default -> {
                    System.out.println("Enter either 'y' or 'n'.");

                }  
            }
            
        }
    }


    private String fastBrute() {

        // check for upper bound.
     while (upperBound < getUserId()) { upperBound *= 2; iterations++;} 

     // set lower range 
     lowerBound = upperBound / 2;

     // while lowerBound is <= to upperbound 
     while (lowerBound <= upperBound) {
        iterations++;
        // middle bound equals the mean value of the upper and lower bounds
        middleBound = lowerBound + (upperBound - lowerBound) / 2;

        // if middle bound = userid returns it if not checks if middle  bound is less then userId if not UpperBound is set equal to middle bound - 1
        if (middleBound == getUserId()) return "ID : " + getUserId() + "\n" + "Iterations: " + iterations;
        else if (middleBound < getUserId())  lowerBound = middleBound + 1;
        else                                upperBound = middleBound - 1;

     }

     // if unable to locate id return is  
     return "ID not found (unexpected). Iterations: " + iterations;
    }
    
}
