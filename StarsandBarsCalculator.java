import java.util.Scanner;
public class StarsandBarsCalculator {

//Method to compute factorial
public long factorial(int n) { //Step 1: set the method to compute factorial n!
		if(n <= 1) {
			return 1;
		} else { 
			return n * factorial(n-1);
		}
	}
	//Start main program
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
        StarsandBarsCalculator sb = new StarsandBarsCalculator();
		System.out.println("Enter number of stars: ");
		int n = scnr.nextInt(); //scanner to output nums of stars in console
		System.out.println("Enter number of bars: " );
		int k = scnr.nextInt();//scanner to output nums of bars in console
		 if (n < 0 || k < 0 || k > n) {
            System.out.println("Invalid input. Make sure that bars is greater than 0, and less than stars.");
            return;
        }
		scnr.close();

        long result = sb.factorial(n) / (sb.factorial(k) * sb.factorial(n - k));
	        System.out.println("Number of integer solutions: " + result);
	    }	
	}


