import java.util.Scanner;//import Scanner and/or JOptionPane

/**
 * Program Description
 * 1) create necessary boolean int and string variables
 * 2) create do while loop for a repeating sequence
 * 3) Prompt user to enter a whole number and use scanner object
 * to assign to number var
 * 4) test if the value is prime in the isPrime method
 * 5) the isPrime method runs the input through a for loop, and 
 * returns true if it is prime, and false if it is not prime
 * 6) create if statement that prints out whether or not a 
 * number was prime
 * 7) prompt user for yes or no to enter another number, and set
 * your string variable to their answer
 * 8) have the dowhile loop continue if their answer is yes, stops if no
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 10/5/2025
 */
public class Prime{ //Remove _Starter.
    public static void main (String[] args) {
        //boolean var isPrime
        boolean isPrime;
        //int var number            //original number to test
        int number;
        //String var playAgain      //string to test to calc another number
        String playAgain;
        do{ //get program working first and then incorporate do while to play again
            //Display message to user, something like Enter a whole number>2 (ie 19) to test if prime
            System.out.print("Enter a whole number to test if prime: ");
            //Create a Scanner object or JOptionPane to get user input and assign to number 
            Scanner keyboard = new Scanner(System.in);
            number = keyboard.nextInt();
            //set isPrime to the result of testForPrime(number)
            isPrime = testForPrime(number);
            //if else to test if isPrime.  Display number and whether prime.
            if(isPrime){
                System.out.println(number + " is prime");
            }else{
                System.out.println(number + " is not prime");
            }
            //Display message to test another number, something like Enter yes to test another number, no to quit
            System.out.print("Enter yes to test another number, or no to quit: ");
            //set playAgain to user choice 
            playAgain = keyboard.next();
        }while(playAgain.equalsIgnoreCase("yes"));//while to see if playAgain is String yes (recommend method that ignores case
    }//end main

    /**
     * tests if a number is a prime number
     * @param the number to be tested for being prime
     * @return returns true if the value is prime, false if not
     */
    //write header here for testForPrime.  Can be public or private, but needs to be static.  Return type? Needs 1 param
    public static boolean testForPrime(int value){
        //int var inNumberSqRt   //gets input from user and takes square root.  this shortens the testing and makes more efficient
        int inNumberSqRt;
        //set inNumberSqRt to (int)Math.sqrt(param var).  NOTE:We need to cast as an int.
        inNumberSqRt = (int)Math.sqrt(value);
        //boolean var isPrimeMeth set to true, assumes number is prime
        boolean isPrimeMeth = true;
        for(int i=2;isPrimeMeth&&i<=inNumberSqRt;i++){  //declare and set int var to 2  //Can start here vs 1 for one less run
           //create an if to see if inNumber is divisible by i
           if(value%i == 0){
               isPrimeMeth = false;
           }
                //if true set isPrimeMeth=?
        }
        return isPrimeMeth;
    }//end testForPrime
}//end Prime