import java.util.Scanner;//import Scanner

/**
 * Program Description
 * 1) create scanner object and distance and time variables
 * 2) prompt user to enter seconds
 * 3) create the table-like output
 * 4) create for loop that goes up from one to the time
 * 5) this loops sets distance to the value from getDistance,
 * and prints out the result with formatting
 * 6) getDistance returns a double for distance, calculated using
 * a formula
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 10/5/2025
 */

public class FallingDistance{ //Remove _Starter.
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;  
    public static void main (String[] args) {
        //create Scanner object
        Scanner keyboard = new Scanner(System.in);
        //double var for distance
        double distance;
        //int var for numOfSecs
        int numOfSecs;
        //Display Please enter how many seconds to compute:
        System.out.print("Enter how many seconds to compute: ");
        //get input from user for numOfSecs
        numOfSecs = keyboard.nextInt();
        //Display Time(secs) Distance(m) such that the output lines up nicely.  Think escape chars here (ie \t
        System.out.println("Time(secs)\tDistance(m)");
        //Possibly add ========= under Time and Distance, see Lab5 output example
        System.out.println("========\t\t=========");
        //for loop that runs for each second
        for(int i = 1; i <= numOfSecs ; i++){
            distance = getDistance(i);
            System.out.printf(i +"\t\t" + "%.1f\n", distance);
        }
        //  distance is assigned by getDistance() that passes current second from for loop
        //  Display current second and distance with nice formatting (2 dec places for distance).  printf will work well here
    } //end main
    /**
     * Method that calculates the distance
     * @param the current time in seconds, as counted down in a for loop
     * @return returns a double value for distance
     */
    //Create getDistance header with correct return type and parameter.  Since static method is calling, must be static. Can be public or private
    public static double getDistance(int time){
        return .5 * ACCELERATION * Math.pow(time, 2);
    }
        //the body just needs to be a single statement, a return that calculates distance.  See Lab5 for the formula
}//end class