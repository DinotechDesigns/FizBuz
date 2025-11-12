package fizbuz;

public class FizzBuzz {
public static void main(String[] args) {
        
        int i = 1; // starting number
		/*
		 * String Public = "flat"; String name = null;
		 */
        
        
        // do-while loop: runs at least once
        do {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
               // System.out.println(name.length());
            }
            
            i++; // increment to move to next number
        } while (i <= 100); // condition to stop at 100
    }

}
